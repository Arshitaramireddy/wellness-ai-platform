package com.wellness.identity.org.service.facade;

import com.wellness.identity.org.service.domain.entity.OrgUser;
import com.wellness.identity.org.service.domain.entity.Tenant;
import com.wellness.identity.org.service.domain.entity.User;
import com.wellness.identity.org.service.dto.*;
import com.wellness.identity.org.service.service.IdentityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class IdentityFacade {

  private final IdentityService svc;

  // ---------------------------------------------------------------------------
  // Minimal wrapper around service — used by controller
  // ---------------------------------------------------------------------------

  public MeResponse me(String orgId, String userId) {
    return svc.me(orgId, userId);
  }

  public OrgDto upsertOrg(CreateOrgRequest req) {
    Tenant t = svc.upsertOrg(req.id(), req.name());
    return new OrgDto(t.getId(), t.getName());
  }

  public UserDto upsertUser(UpsertUserRequest req) {
    User u = svc.upsertUser(req.userId(), req.displayName(), req.email());
    return new UserDto(u.getId(), u.getDisplayName(), u.getEmailNorm(), u.getStatus());
  }

  public void linkUserToOrg(String orgId, UpsertUserRequest req) {
    OrgUser ou = svc.linkUserToOrg(orgId, req.userId(), req.roles());
    // Nothing to return now — simple success link
  }
}

