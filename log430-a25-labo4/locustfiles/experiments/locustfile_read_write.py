"""
Locustfile for load testing store_manager.py
SPDX - License - Identifier: LGPL - 3.0 - or -later
Auteurs : Gabriel C. Ullmann, Fabio Petrillo, 2025
"""
import random
from locust import HttpUser, task, between

class FlaskAPIUser(HttpUser):
    # Temps d'attente entre les requêtes (1 à 3 secondes)
    wait_time = between(1, 3)
    
    # Proportion d'exécution 1:1:1, ce qui signifie : 1/3, 1/3, 1/3 (30 % des appels à chacun)
    @task(1) 
    def orders(self):
        """Test POST /orders endpoint (write)"""
        mock_order = {
            "user_id": random.randint(1, 3),
            "items": [{
                "product_id": random.randint(1, 4),
                "quantity": random.randint(1, 3)
            }]
        }

        if random.randint(1, 10) <= 3:
            mock_order["items"].append({
                "product_id": random.randint(1, 4),
                "quantity": random.randint(1, 3)
            })
            mock_order["items"].append({
                "product_id": random.randint(1, 4),
                "quantity": random.randint(1, 3)
            })

        with self.client.post(
            "/orders",
            json=mock_order,
            headers={"Content-Type": "application/json"},
            catch_response=True
        ) as response:
            try:
                data = response.json()
            except ValueError:
                response.failure(f"Invalid JSON response: {response.text}")
                return

            if response.status_code in [200, 201] and isinstance(data, dict) and "order_id" in data:
                response.success()
            else:
                response.failure(f"Erreur : {response.status_code} - {getattr(data, 'get', lambda *_: 'Unknown error')('error')}")

    @task(1)
    def highest_spenders(self):
        """Test GET /orders/reports/highest-spenders endpoint (read)"""
        with self.client.get("/orders/reports/highest-spenders", catch_response=True) as response:
            try:
                data = response.json()
            except ValueError:
                response.failure(f"Invalid JSON response: {response.text}")
                return

            if response.status_code in [200, 201] and isinstance(data, list):
                response.success()
            else:
                response.failure(f"Erreur : {response.status_code} - {getattr(data, 'get', lambda *_: 'Unknown error')('error')}")

    @task(1) 
    def best_sellers(self):
        """Test GET /orders/reports/best-sellers endpoint (read)"""
        with self.client.get("/orders/reports/best-sellers", catch_response=True) as response:
            try:
                data = response.json()
            except ValueError:
                response.failure(f"Invalid JSON response: {response.text}")
                return

            if response.status_code in [200, 201] and isinstance(data, list):
                response.success()
            else:
                response.failure(f"Erreur : {response.status_code} - {getattr(data, 'get', lambda *_: 'Unknown error')('error')}")
