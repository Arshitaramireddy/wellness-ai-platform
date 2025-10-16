package com.wellness.identity.org.service.service;

import com.wellness.identity.org.service.domain.entity.OrgUser;
import com.wellness.identity.org.service.domain.entity.Tenant;
import com.wellness.identity.org.service.domain.entity.User;
import com.wellness.identity.org.service.dto.MeResponse;

public interface IdentityService {
  Tenant upsertOrg(String id, String name);
  User   upsertUser(String userId, String displayName, String email);
  OrgUser linkUserToOrg(String orgId, String userId, String roles);
  MeResponse me(String orgId, String userId);
}

