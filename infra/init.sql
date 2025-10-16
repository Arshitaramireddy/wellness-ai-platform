-- Minimal schema bootstrap (extend later)
CREATE TABLE IF NOT EXISTS tenants (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  name TEXT NOT NULL,
  schema_name TEXT NOT NULL UNIQUE,
  created_at TIMESTAMPTZ DEFAULT NOW()
);

-- demo org
INSERT INTO tenants (name, schema_name)
VALUES ('Acme Health', 'org_acme')
ON CONFLICT DO NOTHING;
