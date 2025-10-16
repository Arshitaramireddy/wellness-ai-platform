package com.wellness.identity.org.service.repo;

import com.wellness.identity.org.service.domain.entity.OrgUser;
import com.wellness.identity.org.service.domain.entity.Tenant;
import com.wellness.identity.org.service.domain.entity.User;

import java.util.Optional;

public interface IdentityRepository {
  Optional<Tenant> findOrg(String id);
  Optional<User>   findUser(String id);
  boolean isMember(String orgId, String userId);

  int createOrg(Tenant t);
  int upsertUser(User u);
  int addMembership(OrgUser ou);
}
