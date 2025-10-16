from fastapi import FastAPI, Header
app = FastAPI(title="recommendations-service")

@app.get("/health")
def health(): return {"status":"ok"}

@app.get("/profiles/{user_id}")
def get_profile(user_id: str, x_org: str | None = Header(default=None)):
    # only chat-orchestrator exposes this path in demo; others will have different endpoints
    return {"userId": user_id, "gender":"female", "activityLevel":"moderate"}
