"""
Store manager application
SPDX - License - Identifier: LGPL - 3.0 - or -later
Auteurs : Gabriel C. Ullmann, Fabio Petrillo, 2025
"""

from views.user_view import UserView
from views.product_view import ProductView

if __name__ == '__main__':
    print("===== LE MAGASIN DU COIN =====")
    while True:
        print("\n1. Utilisateurs\n2. Produits\n3. Quitter")
        c = input("Choisissez une section: ").strip()
        if c == '1':
            UserView.show_options()
        elif c == '2':
            ProductView.show_options()
        elif c == '3':
            break
        else:
            print("Option invalide.")
