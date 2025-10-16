package com.wellness.identity.org.service.domain.entity;

import lombok.*;
import java.time.Instant;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class Tenant {
  private String id;
  private String name;
  private Instant createdAt;
}
