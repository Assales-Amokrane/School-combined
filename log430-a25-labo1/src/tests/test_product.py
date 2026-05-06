from daos.product_dao import ProductDAO
from models.product import Product

dao = ProductDAO()

def test_product_select():
    products = dao.select_all()
    assert isinstance(products, list)
    for p in products:
        assert isinstance(p, Product)

def test_product_insert():
    p = Product(None, 'Goblin', 'Tinkerer', 4.99)
    pid = dao.insert(p)
    try:
        products = dao.select_all()
        ids = [x.id for x in products]
        assert pid in ids
    finally:
        if pid:
            dao.delete(pid)

def test_product_update():
    p = Product(None, 'Chaton gris', 'Amokrane', 999.99)
    pid = dao.insert(p)

    p.id = pid
    p.name = 'Chat gris'
    p.price = 1.00
    dao.update(p)

    try:
        products = dao.select_all()
        updated = _find_by_id(products, pid)
        assert updated is not None
        assert updated.name == 'Chat gris'
        assert updated.brand == 'Amokrane'
    finally:
        dao.delete(pid)

def test_product_delete():
    p = Product(None, 'Chaton', 'Amokrane', 12.99)
    pid = dao.insert(p)
    dao.delete(pid)
    products = dao.select_all()
    assert _find_by_id(products, pid) is None


def _find_by_id(products, pid):
    return next((p for p in products if p.id == pid), None)
