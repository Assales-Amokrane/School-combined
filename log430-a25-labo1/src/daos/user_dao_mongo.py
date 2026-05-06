"""
User DAO (MongoDB)
SPDX - License - Identifier: LGPL - 3.0 - or -later
Auteurs : Gabriel C. Ullmann, Fabio Petrillo, 2025
"""

import os
from dotenv import load_dotenv
from pymongo import MongoClient
from bson import ObjectId
from models.user import User

class UserDAOMongo:
    def __init__(self):
        load_dotenv(".env")
        mongo_uri = os.getenv("MONGODB_HOST", "mongodb://127.0.0.1:27017")
        db_name = os.getenv("MONGODB_DB_NAME") or os.getenv("MYSQL_DB_NAME") or "mydb"

        self.client = MongoClient(mongo_uri)
        self.db = self.client[db_name]
        self.col = self.db["users"]

    def select_all(self):
        docs = self.col.find({}, {"name": 1, "email": 1})
        return [User(str(d["_id"]), d.get("name"), d.get("email")) for d in docs]

    def insert(self, user):
        res = self.col.insert_one({"name": user.name, "email": user.email})
        return str(res.inserted_id)

    def update(self, user):
        if not hasattr(user, "id") or user.id is None:
            raise ValueError("User.id est requis pour UPDATE")
        oid = ObjectId(user.id) if not isinstance(user.id, ObjectId) else user.id
        res = self.col.update_one(
            {"_id": oid},
            {"$set": {"name": user.name, "email": user.email}}
        )
        return res.modified_count

    def delete(self, user_id):
        oid = ObjectId(user_id) if not isinstance(user_id, ObjectId) else user_id
        res = self.col.delete_one({"_id": oid})
        return res.deleted_count

    def delete_all(self):
        res = self.col.delete_many({})
        return res.deleted_count

    def close(self):
        try:
            self.client.close()
        except Exception:
            pass
