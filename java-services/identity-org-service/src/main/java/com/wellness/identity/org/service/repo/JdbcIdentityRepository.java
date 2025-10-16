package com.wellness.identity.org.service.repo;

import com.wellness.identity.org.service.domain.entity.OrgUser;
import com.wellness.identity.org.service.domain.entity.Tenant;
import com.wellness.identity.org.service.domain.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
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
    String sql = "SELECT id,name,created_at FROM tenants WHERE id=?";
    return jdbc.query(sql, rs -> rs.next() ? Optional.of(mapTenant(rs)) : Optional.empty(), id);
  }

  @Override
  public Optional<User> findUser(String id) {
    String sql = "SELECT id,display_name,email_norm,status,created_at FROM users WHERE id=?";
    return jdbc.query(sql, rs -> rs.next() ? Optional.of(mapUser(rs)) : Optional.empty(), id);
  }

  @Override
  public boolean isMember(String orgId, String userId) {
    Integer c = jdbc.queryForObject(
            "SELECT COUNT(*) FROM org_users WHERE org_id=? AND user_id=?",
            Integer.class, orgId, userId);
    return c != null && c > 0;
  }

  // ---------- mutations ----------
  @Override
  public int createOrg(Tenant t) {
    // idempotent insert if not exists
    return jdbc.update(
            "MERGE INTO tenants (id, name, created_at) KEY(id) VALUES (?,?,?)",
            t.getId(), t.getName(),
            java.sql.Timestamp.from(t.getCreatedAt() == null ? Instant.now() : t.getCreatedAt()));
  }

  @Override
  public int upsertUser(User u) {
    // try update then insert if no rows
    int updated = jdbc.update(
            "UPDATE users SET display_name=?, email_norm=?, status=? WHERE id=?",
            u.getDisplayName(), u.getEmailNorm(), u.getStatus(), u.getId()
    );
    if (updated == 0) {
      return jdbc.update(
              "INSERT INTO users (id, display_name, email_norm, status, created_at) VALUES (?,?,?,?,?)",
              u.getId(), u.getDisplayName(), u.getEmailNorm(),
              u.getStatus() == null ? "active" : u.getStatus(),
              java.sql.Timestamp.from(u.getCreatedAt() == null ? Instant.now() : u.getCreatedAt())
      );
    }
    return updated;
  }

  @Override
  public int addMembership(OrgUser ou) {
    // upsert by PK (org_id,user_id)
    int updated = jdbc.update(
            "UPDATE org_users SET roles=? WHERE org_id=? AND user_id=?",
            ou.getRoles(), ou.getOrgId(), ou.getUserId()
    );
    if (updated == 0) {
      return jdbc.update(
              "INSERT INTO org_users (org_id, user_id, roles) VALUES (?,?,?)",
              ou.getOrgId(), ou.getUserId(), ou.getRoles()
      );
    }
    return updated;
  }
}
