FROM ubuntu:latest
LABEL authors="chittmellavarun"

ENTRYPOINT ["top", "-b"]
FROM python:3.11-slim
WORKDIR /app

RUN apt-get update && apt-get install -y --no-install-recommends curl && rm -rf /var/lib/apt/lists/*

COPY python-services/recommendations-service/requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

COPY python-services/recommendations-service/app ./app

ENV APP_PORT=9002
EXPOSE 9002

HEALTHCHECK --interval=15s --timeout=3s --retries=10 \
  CMD curl -fsS http://localhost:${APP_PORT}/health || exit 1

CMD ["python","-m","uvicorn","app.main:app","--host","0.0.0.0","--port","9000"]
