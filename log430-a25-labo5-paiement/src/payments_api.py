"""
Mock Payment Microservice using Flask
SPDX - License - Identifier: LGPL - 3.0 - or -later
Auteurs : Gabriel C. Ullmann, Fabio Petrillo, 2025
"""
from flask import Flask, request, jsonify
from controllers.payment_controller import add_payment, process_payment, get_payment
from logger import Logger
log = Logger.get_instance("payments_api")
log.info("log are ready for payments_api")

import config
from event_management.handler_registry import HandlerRegistry
from handler.stock_decreased_handler import StockDecreasedHandler
from event_management.order_event_consumer import OrderEventConsumer

registry = HandlerRegistry()
registry.register(StockDecreasedHandler())
consumer_service = OrderEventConsumer(
    bootstrap_servers=config.KAFKA_HOST,
    topic=config.KAFKA_TOPIC,
    group_id=config.KAFKA_GROUP_ID,
    registry=registry
)
consumer_service.start()

app = Flask(__name__)

@app.route("/")
def home():
    """Handle requests to base URL of the microservice """
    return jsonify({"service": "PaymentMicroservice", "status": "running"})

@app.route("/payments", methods=["POST"])
def post_add_payment():
    """Create a new payment"""
    print("Endpoint: POST /payments")
    try:
        log.info("Received request to add payment")
        result = add_payment(request)
        return jsonify(result), 201
    except Exception as e:
        print(e)
        return jsonify({"error": str(e)}), 400

@app.route("/payments/process/<int:payment_id>", methods=["POST"])
def post_process_payment(payment_id):
    """Process a simulated credit card payment"""
    print(f"Endpoint: POST /payments/process/{payment_id}")
    try:
        credit_card_data = request.get_json() or {}
        result = process_payment(payment_id, credit_card_data)
        return jsonify(result)
    except Exception as e:
        return jsonify({"error": str(e)}), 400
    
@app.route("/payments/<int:payment_id>", methods=["GET"])
def get_payment_details(payment_id):
    """Get payment details for a specific payment ID"""
    try:
        payment_data = get_payment(payment_id)
        return jsonify(payment_data)
    except Exception as e:
        return jsonify({"error": str(e)}), 404

@app.errorhandler(404)
def handle_404(error):
    """Handle 404 errors with JSON response"""
    print(error)
    return jsonify({"error": "Endpoint ou ressource introuvable"}), 404

# Start Flask app
if __name__ == "__main__":
    app.run(host='0.0.0.0', port=5009, debug=True)