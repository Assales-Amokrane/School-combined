import requests
import config
from logger import Logger
from handlers.handler import Handler
from order_saga_state import OrderSagaState

class DecreaseStockHandler(Handler):
    """
    Étape 2 : diminuer le stock dans Store Manager (via l'API Gateway).
    - run(): pour chaque item, GET /stocks/:id -> calcule (current - qty) -> POST /stocks {product_id, quantity}
      En cas d'échec, on renvoie CANCELLING_ORDER pour compenser la commande.
    - rollback(): opération inverse (current + qty) -> POST /stocks, puis on renvoie CANCELLING_ORDER.
    """

    def __init__(self, items):
        super().__init__()
        self.items = items  # liste de dicts: {"product_id": int, "quantity": int}

    def _stocks_base(self) -> str:
        return f"{config.API_GATEWAY_URL}/store-api/stocks"

    def _get_current_qty(self, product_id: int) -> int | None:
        url = f"{self._stocks_base()}/{product_id}"
        self.logger.debug("GET %s", url)
        try:
            resp = requests.get(url)
            if 200 <= resp.status_code < 300: # 200 ou 201 etc
                data = resp.json() or {}
                return int(data.get("quantity", 0))
            self.logger.error("GET %s -> %s %s", url, resp.status_code, getattr(resp, "text", ""))
        except Exception as ex:
            self.logger.exception("Erreur GET stock: %s", ex)
        return None

    def _set_abs_qty(self, product_id: int, new_quantity: int) -> bool:
        url = self._stocks_base()
        payload = {"product_id": product_id, "quantity": new_quantity}
        self.logger.debug("POST %s payload=%s", url, payload)
        try:
            resp = requests.post(url, json=payload, timeout=5)
            if 200 <= resp.status_code < 300:
                return True
            self.logger.error("POST %s -> %s %s", url, resp.status_code, getattr(resp, "text", ""))
            return False
        except Exception as ex:
            self.logger.exception("Erreur POST stock: %s", ex)
            return False

    def run(self) -> OrderSagaState:
        self.logger.info("Saga: DECREASING_STOCK - début")
        if not self.items:
            self.logger.error("Aucun item à traiter (DECREASING_STOCK).")
            return OrderSagaState.CANCELLING_ORDER

        for it in self.items:
            pid = int(it["product_id"])
            qty = int(it["quantity"])
            current = self._get_current_qty(pid)
            if current is None:
                self.logger.error("Stock actuel introuvable pour product_id=%s", pid)
                return OrderSagaState.CANCELLING_ORDER
            if current < qty:
                self.logger.warning("Stock insuffisant (pid=%s, current=%s, demande=%s)", pid, current, qty)
                # we won't do anything for now
                # return OrderSagaState.CANCELLING_ORDER

            target = current - qty
            if not self._set_abs_qty(pid, target):
                self.logger.warning("Échec de mise à jour stock (pid=%s -> %s)", pid, target)
                return OrderSagaState.CANCELLING_ORDER

        self.logger.debug("La sortie des articles du stock a réussi")
        return OrderSagaState.CREATING_PAYMENT

    def rollback(self) -> OrderSagaState: # logic error here? Pottential bugs?
        self.logger.info("Saga: ROLLBACK DECREASING_STOCK - début")
        had_error = False

        for it in self.items or []:
            pid = int(it["product_id"])
            qty = int(it["quantity"])
            current = self._get_current_qty(pid)
            if current is None:
                self.logger.error("Rollback: stock actuel introuvable (pid=%s)", pid)
                had_error = True
                continue

            target = current + qty
            if not self._set_abs_qty(pid, target):
                self.logger.error("Rollback: échec restore stock (pid=%s -> %s)", pid, target)
                had_error = True

        if had_error:
            self.logger.warning("Rollback stock partiellement échoué. Vérification manuelle requise.")

        self.logger.info("Saga: ROLLBACK DECREASING_STOCK - fin - CANCELLING_ORDER")
        return OrderSagaState.CANCELLING_ORDER
