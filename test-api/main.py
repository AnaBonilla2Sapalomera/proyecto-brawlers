from fastapi import FastAPI

app = FastAPI()

USERS = {
    1: {"id": 1, "username": "Ana", "email": "ana@example.com"},
    2: {"id": 2, "username": "Carlos", "email": "carlos@example.com"},
    3: {"id": 3, "username": "Lucía", "email": "lucia@example.com"},
    4: {"id": 4, "username": "Miguel", "email": "miguel@example.com"},
    5: {"id": 5, "username": "Sofía", "email": "sofia@example.com"},
}


@app.get("/api/users")
async def read_users():
    return {"users": [user for user in USERS.values()]}


@app.get("/api/users/{user_id}")
async def read_user(user_id: int):
    user = USERS.get(user_id)
    if not user:
        return {"error": "User not found"}
    return user
