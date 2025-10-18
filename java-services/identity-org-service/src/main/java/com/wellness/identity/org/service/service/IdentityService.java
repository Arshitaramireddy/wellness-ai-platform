package com.wellness.identity.org.service.service;

import com.wellness.identity.org.service.domain.entity.OrgUser;
import com.wellness.identity.org.service.domain.entity.Tenant;
import com.wellness.identity.org.service.domain.entity.User;
import com.wellness.identity.org.service.dto.MeResponse;
import com.wellness.identity.org.service.dto.LoginRequest;
import com.wellness.identity.org.service.dto.RegisterRequest;

public interface IdentityService {

  //  Existing Org/User CRUD ops
  Tenant upsertOrg(String id, String name);
  User upsertUser(String userId, String displayName, String email);
  OrgUser linkUserToOrg(String orgId, String userId, String roles);
  MeResponse me(String orgId, String userId);

  //  New Authentication ops
  Object register(RegisterRequest request);
  Object login(LoginRequest request);
}
