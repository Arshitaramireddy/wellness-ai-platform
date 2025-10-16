package com.wellness.identity.org.service.dto;

import jakarta.validation.constraints.NotBlank;

public record UpsertUserRequest(
  @NotBlank String userId,
  String displayName,
  String email,
  String roles
) {}
