package com.wellness.identity.org.service.dto;

import jakarta.validation.constraints.NotBlank;
public record CreateOrgRequest(@NotBlank String id, @NotBlank String name) {}
