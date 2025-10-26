package com.wellness.identity.org.service.repo;

import com.wellness.identity.org.service.domain.entity.OrgUser;
import com.wellness.identity.org.service.domain.entity.Tenant;
import com.wellness.identity.org.service.domain.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JdbcIdentityRepository implements IdentityRepository {

  private final JdbcTemplate jdbc;

  // ---------- mappers ----------
  private Tenant mapTenant(ResultSet rs) throws SQLException {
    return Tenant.builder()
            .id(rs.getString("id"))
            .name(rs.getString("name"))
            .createdAt(rs.getTimestamp("created_at").toInstant())
            .build();
  }

  private User mapUser(ResultSet rs) throws SQLException {
    return User.builder()
            .id(rs.getString("id"))
            .displayName(rs.getString("display_name"))
            .emailNorm(rs.getString("email_norm"))
            .status(rs.getString("status"))
            .createdAt(rs.getTimestamp("created_at").toInstant())
            .build();
  }

  // ---------- queries ----------
  @Override
  public Optional<Tenant> findOrg(String id) {
    String sql = "SELECT id, name, created_at FROM tenants WHERE id = ?";
    return jdbc.query(sql, rs -> rs.next() ? Optional.of(mapTenant(rs)) : Optional.empty(), id);
  }

  @Override
  public Optional<User> findUser(String id) {
    String sql = "SELECT id, display_name, email_norm, status, created_at FROM users WHERE id = ?";
    return jdbc.query(sql, rs -> rs.next() ? Optional.of(mapUser(rs)) : Optional.empty(), id);
  }

  @Override
  public boolean isMember(String orgId, String userId) {
    Integer c = jdbc.queryForObject(
            "SELECT COUNT(*) FROM org_users WHERE org_id = ? AND user_id = ?",
            Integer.class, orgId, userId);
    return c != null && c > 0;
  }

  // ---------- mutations (Postgres) ----------
  @Override
  public int createOrg(Tenant t) {
    // upsert by id
    String sql = """
        INSERT INTO tenants (id, name, created_at)
        VALUES (?, ?, ?)
        ON CONFLICT (id) DO UPDATE SET
          name = EXCLUDED.name
        """;
    return jdbc.update(sql,
            t.getId(),
            t.getName(),
            Timestamp.from(t.getCreatedAt() == null ? Instant.now() : t.getCreatedAt()));
  }

  @Override
  public int upsertUser(User u) {
    String sql = """
        INSERT INTO users (id, display_name, email_norm, status, created_at)
        VALUES (?, ?, ?, COALESCE(?, 'active'), ?)
        ON CONFLICT (id) DO UPDATE SET
          display_name = EXCLUDED.display_name,
          email_norm   = EXCLUDED.email_norm,
          status       = EXCLUDED.status
        """;
    return jdbc.update(sql,
            u.getId(),
            u.getDisplayName(),
            u.getEmailNorm(),
            u.getStatus(),
            Timestamp.from(u.getCreatedAt() == null ? Instant.now() : u.getCreatedAt()));
  }

  @Override
  public int addMembership(OrgUser ou) {
    String sql = """
        INSERT INTO org_users (org_id, user_id, roles)
        VALUES (?, ?, ?)
        ON CONFLICT (org_id, user_id) DO UPDATE SET
          roles = EXCLUDED.roles
        """;
    return jdbc.update(sql, ou.getOrgId(), ou.getUserId(), ou.getRoles());
  }
}
