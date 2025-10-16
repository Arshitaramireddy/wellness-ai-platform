CREATE TABLE IF NOT EXISTS tenants (
  id VARCHAR(64) PRIMARY KEY,
  name TEXT NOT NULL,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS users (
  id VARCHAR(64) PRIMARY KEY,
  display_name TEXT,
  email_norm TEXT,
  status TEXT DEFAULT 'active',
  created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS org_users (
  org_id VARCHAR(64) NOT NULL,
  user_id VARCHAR(64) NOT NULL,
  roles TEXT DEFAULT 'user',
  PRIMARY KEY (org_id, user_id)
);

-- demo seed
MERGE INTO tenants (id, name) KEY(id) VALUES ('acme','Acme Health');
MERGE INTO users (id, display_name, email_norm) KEY(id) VALUES ('u1','Demo User','u1@example.com');
MERGE INTO org_users (org_id, user_id, roles) KEY(org_id, user_id) VALUES ('acme','u1','user');
