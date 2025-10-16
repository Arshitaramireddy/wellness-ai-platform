package com.wellness.identity.org.service.service;

import com.wellness.identity.org.service.domain.entity.OrgUser;
import com.wellness.identity.org.service.domain.entity.Tenant;
import com.wellness.identity.org.service.domain.entity.User;
import com.wellness.identity.org.service.dto.MeResponse;
import com.wellness.identity.org.service.dto.OrgDto;
import com.wellness.identity.org.service.dto.UserDto;
import com.wellness.identity.org.service.repo.IdentityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class DefaultIdentityService implements IdentityService {

  private final IdentityRepository repo;

  @Override
  public Tenant upsertOrg(String id, String name) {
    return repo.findOrg(id).orElseGet(() -> {
      Tenant t = Tenant.builder().id(id).name(name).createdAt(Instant.now()).build();
      repo.createOrg(t);
      return t;
    });
  }

  @Override
  public User upsertUser(String userId, String displayName, String email) {
    return repo.findUser(userId).orElseGet(() -> {
      String emailNorm = email == null ? null : email.toLowerCase(Locale.ROOT);
      User u = User.builder()
              .id(userId).displayName(displayName).emailNorm(emailNorm)
              .status("active").createdAt(Instant.now())
              .build();
      repo.upsertUser(u);
      return u;
    });
  }

  @Override
  public OrgUser linkUserToOrg(String orgId, String userId, String roles) {
    OrgUser ou = OrgUser.builder()
            .orgId(orgId).userId(userId).roles(roles == null ? "user" : roles)
            .build();
    repo.addMembership(ou);
    return ou;
  }

  @Override
  public MeResponse me(String orgId, String userId) {
    var org  = repo.findOrg(orgId).orElse(null);
    var user = repo.findUser(userId).orElse(null);
    boolean isMember = repo.isMember(orgId, userId);
    return new MeResponse(
            user == null ? null : new UserDto(user.getId(), user.getDisplayName(), user.getEmailNorm(), user.getStatus()),
            org  == null ? null : new OrgDto(org.getId(), org.getName()),
            isMember
    );
  }
}
