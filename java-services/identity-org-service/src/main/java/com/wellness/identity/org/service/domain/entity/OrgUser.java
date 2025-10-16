package com.wellness.identity.org.service.domain.entity;

import lombok.*;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class OrgUser {
  private String orgId;
  private String userId;
  private String roles; // e.g. "user,admin"
}
