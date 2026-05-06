"""
Handler: create payment transaction
SPDX - License - Identifier: LGPL - 3.0 - or -later
Auteurs : Gabriel C. Ullmann, Fabio Petrillo, 2025
"""
import requests
from logger import Logger
from handlers.handler import Handler
from order_saga_state import OrderSagaState
import config

class CreatePaymentHandler(Handler):
    """ Handle the creation of a payment transaction for a given order. Trigger rollback of previous steps in case of failure. """

    def __init__(self, order_id, user_id):
        """ Constructor method """
        self.order_id = order_id
        self.user_id = user_id
        self.total_amount = 0
        super().__init__()

    def _orders_base(self) -> str:
        return f"{config.API_GATEWAY_URL}/store-api/orders"

    def _payments_base(self) -> str:
        return f"{config.API_GATEWAY_URL}/payments-api/payments"

    def _fetch_order_total(self) -> int | float | None:
        """Récupère le total de la commande depuis Store Manager"""
        url = f"{self._orders_base()}/{self.order_id}"
        self.logger.debug("GET %s", url)
        try:
            resp = requests.get(url, timeout=5)
            if not (200 <= resp.status_code < 300):
                self.logger.error("GET %s -> %s %s", url, resp.status_code, getattr(resp, "text", ""))
                return None

            data = resp.json() or {}
            total = data.get("total_amount")
            if total is None:
                self.logger.error("Le champ total_amount/total/amount est absent dans la réponse: %s", data)
                return None

            return float(total)
        except Exception as ex:
            self.logger.exception("Erreur GET order total: %s", ex)
            return None

    def _create_payment(self, amount: float) -> bool:
        """Crée une transaction de paiement côté Payments API"""
        url = self._payments_base()
        payload = {
            "order_id": self.order_id,
            "total_amount": amount,
            "user_id": self.user_id
        }
        self.logger.debug("POST %s payload=%s", url, payload)
        try:
            resp = requests.post(url, json=payload, timeout=5)
            if 200 <= resp.status_code < 300:
                self.logger.debug("Paiement accepté: %s", getattr(resp, "text", ""))
                return True
            self.logger.error("POST %s -> %s %s", url, resp.status_code, getattr(resp, "text", ""))
            return False
        except Exception as ex:
            self.logger.exception("Erreur POST payment: %s", ex)
            return False

    def run(self):
        """Call payment microservice to generate payment transaction"""
        try:
            total = self._fetch_order_total()
            if total is None:
                self.logger.error("Impossible de récupérer le total de la commande (order_id=%s)", self.order_id)
                return OrderSagaState.INCREASING_STOCK

            self.total_amount = total

            created = self._create_payment(self.total_amount)
            if created:
                self.logger.debug("La création d'une transaction de paiement a réussi")
                return OrderSagaState.COMPLETED
            else:
                self.logger.error("La création d'une transaction de paiement a échoué (order_id=%s)", self.order_id)
                return OrderSagaState.INCREASING_STOCK

        except Exception as e:
            self.logger.error("La création d'une transaction de paiement a échoué : " + str(e))
            return OrderSagaState.INCREASING_STOCK
        
    def rollback(self):
        """Call payment microservice to delete payment transaction"""
        # ATTENTION: Nous pourrions utiliser cette méthode si nous avions des étapes supplémentaires, mais ce n'est pas le cas actuellement, elle restera donc INUTILISÉE.
        self.logger.debug("La suppression d'une transaction de paiement a réussi")
        return OrderSagaState.INCREASING_STOCK
