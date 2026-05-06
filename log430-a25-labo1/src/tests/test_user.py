from uuid import uuid4
from daos.user_dao import UserDAO
from models.user import User

dao = UserDAO()

def test_user_select():
    user_list = dao.select_all()
    assert isinstance(user_list, list)

def test_user_insert():
    email = f"hamilton+{uuid4().hex[:8]}@example.com"
    user = User(None, 'Margaret Hamilton', email)
    dao.insert(user)
    emails = [u.email for u in dao.select_all()]
    assert email in emails

def test_user_update():
    email_before = f"babbage_before+{uuid4().hex[:8]}@example.com"
    user = User(None, 'Charles Babbage', email_before)
    user_id = dao.insert(user)

    email_after = f"babbage_after+{uuid4().hex[:8]}@example.com"
    user.id = user_id
    user.email = email_after
    dao.update(user)

    emails = [u.email for u in dao.select_all()]
    assert email_after in emails

def test_user_delete():
    email = f"engelbart+{uuid4().hex[:8]}@example.com"
    user = User(None, 'Douglas Engelbart', email)
    user_id = dao.insert(user)
    dao.delete(user_id)

    emails = [u.email for u in dao.select_all()]
    assert email not in emails
