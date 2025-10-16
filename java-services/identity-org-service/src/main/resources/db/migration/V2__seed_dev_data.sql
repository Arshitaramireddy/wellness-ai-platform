-- Seed tenant
MERGE INTO tenants (id, name, created_at)
KEY(id)
VALUES ('acme', 'Acme Inc', CURRENT_TIMESTAMP);

-- Seed user
MERGE INTO users (id, display_name, email_norm, status, created_at)
KEY(id)
VALUES ('u1', 'Dev User', 'dev@example.com', 'active', CURRENT_TIMESTAMP);

-- Seed membership (composite PK)
MERGE INTO org_users (org_id, user_id, roles)
KEY(org_id, user_id)
VALUES ('acme', 'u1', 'admin');
