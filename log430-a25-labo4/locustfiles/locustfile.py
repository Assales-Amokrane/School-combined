"""
Locustfile for load testing store_manager.py
SPDX - License - Identifier: LGPL - 3.0 - or -later
Auteurs : Gabriel C. Ullmann, Fabio Petrillo, 2025
"""
import random
from locust import HttpUser, task, between

class FlaskAPIUser(HttpUser):
    wait_time = between(1, 3)

    @task(1)
    def orders(self):
        mock_order = {
            "user_id": random.randint(1, 3),
            "items": [{
                "product_id": random.randint(1, 3),
                "quantity": random.randint(1, 3)
            }]
        }

        if random.randint(1, 10) <= 3:
            mock_order["items"].append({
                "product_id": random.randint(1, 3),
                "quantity": random.randint(1, 3)
            })
            mock_order["items"].append({
                "product_id": random.randint(1, 3),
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

            if response.status_code == 201 and isinstance(data, dict) and "order_id" in data:
                response.success()
            else:
                response.failure(f"Erreur : {response.status_code} - {getattr(data, 'get', lambda *_: 'Unknown error')('error')}")

    @task(1)
    def highest_spenders(self):
        with self.client.get("/orders/reports/highest-spenders", catch_response=True) as response:
            try:
                data = response.json()
            except ValueError:
                response.failure(f"Invalid JSON response: {response.text}")
                return

            if response.status_code == 200 and isinstance(data, list):
                response.success()
            else:
                response.failure(f"Erreur : {response.status_code} - {getattr(data, 'get', lambda *_: 'Unknown error')('error')}")

    @task(1)
    def best_sellers(self):
        with self.client.get("/orders/reports/best-sellers", catch_response=True) as response:
            try:
                data = response.json()
            except ValueError:
                response.failure(f"Invalid JSON response: {response.text}")
                return

            if response.status_code == 200 and isinstance(data, list):
                response.success()
            else:
                response.failure(f"Erreur : {response.status_code} - {getattr(data, 'get', lambda *_: 'Unknown error')('error')}")
