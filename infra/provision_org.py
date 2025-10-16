#!/usr/bin/env python3
import os, psycopg2, sys
org = sys.argv[1] if len(sys.argv)>1 else "demo"
schema = f"org_{org}"
dsn = os.getenv("PG_DSN","dbname=wellness user=wellness password=wellness host=localhost port=5432")
conn = psycopg2.connect(dsn); cur = conn.cursor()
cur.execute("INSERT INTO tenants (name, schema_name) VALUES (%s,%s) ON CONFLICT DO NOTHING", (org, schema))
cur.execute(f"CREATE SCHEMA IF NOT EXISTS {schema};")
conn.commit(); cur.close(); conn.close()
print(f"Provisioned schema {schema}")
