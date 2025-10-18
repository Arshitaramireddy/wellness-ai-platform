package com.wellness.identity.org.service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        @NotBlank String orgId,
        @NotBlank String userId,
        @NotBlank String displayName,
        @Email String email,
        @NotBlank String password
) {}
