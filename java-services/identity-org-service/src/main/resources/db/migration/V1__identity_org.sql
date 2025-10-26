
-- Tenants (organizations)
CREATE TABLE IF NOT EXISTS tenants (
  id          VARCHAR(64) PRIMARY KEY,
  name        VARCHAR(255) NOT NULL,
  created_at  TIMESTAMPTZ  NOT NULL DEFAULT now()
);

-- Platform users (logical users keyed by your external id)
CREATE TABLE IF NOT EXISTS users (
  id            VARCHAR(64) PRIMARY KEY,
  display_name  VARCHAR(255),
  email_norm    VARCHAR(320),                 -- store normalized (lowercased) email
  status        VARCHAR(32)  NOT NULL DEFAULT 'active',
  created_at    TIMESTAMPTZ  NOT NULL DEFAULT now()
);

-- Avoid duplicate normalized emails if you want uniqueness
CREATE UNIQUE INDEX IF NOT EXISTS ux_users_email_norm
  ON users (email_norm);

-- Membership of users in orgs
CREATE TABLE IF NOT EXISTS org_users (
  org_id  VARCHAR(64) NOT NULL REFERENCES tenants(id) ON DELETE CASCADE,
  user_id VARCHAR(64) NOT NULL REFERENCES users(id)   ON DELETE CASCADE,
  roles   VARCHAR(255) NOT NULL DEFAULT 'user',
  PRIMARY KEY (org_id, user_id)
);

-- Auth table for email/password logins (separate from logical users)
CREATE TABLE IF NOT EXISTS auth_users (
  id         BIGSERIAL PRIMARY KEY,
  email      VARCHAR(320) NOT NULL UNIQUE,
  password   VARCHAR(255) NOT NULL,
  full_name  VARCHAR(255),
  created_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);
