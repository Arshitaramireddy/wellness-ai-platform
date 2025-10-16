package com.wellness.identity.org.service.domain.entity;

import lombok.*;
import java.time.Instant;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class User {
  private String id;
  private String displayName;
  private String emailNorm;
  private String status;       // active, disabled
  private Instant createdAt;
}
