
-- Seed tenant (upsert by PK id)
INSERT INTO tenants (id, name, created_at)
VALUES ('acme', 'Acme Inc', now())
ON CONFLICT (id) DO UPDATE
SET name = EXCLUDED.name;

-- Seed user (upsert by PK id)
INSERT INTO users (id, display_name, email_norm, status, created_at)
VALUES ('u1', 'Dev User', 'dev@example.com', 'active', now())
ON CONFLICT (id) DO UPDATE
SET display_name = EXCLUDED.display_name,
    email_norm   = EXCLUDED.email_norm,
    status       = EXCLUDED.status;

-- Seed membership (upsert by composite PK (org_id, user_id))
INSERT INTO org_users (org_id, user_id, roles)
VALUES ('acme', 'u1', 'admin')
ON CONFLICT (org_id, user_id) DO UPDATE
SET roles = EXCLUDED.roles;