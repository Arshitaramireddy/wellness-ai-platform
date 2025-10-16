#!/usr/bin/env python3
import os, psycopg2, json
dsn = os.getenv("PG_DSN","dbname=wellness user=wellness password=wellness host=localhost port=5432")
conn = psycopg2.connect(dsn); cur = conn.cursor()
cur.execute("SELECT 1;")
print("Connected. Add your seed SQL here.")
conn.commit(); cur.close(); conn.close()
