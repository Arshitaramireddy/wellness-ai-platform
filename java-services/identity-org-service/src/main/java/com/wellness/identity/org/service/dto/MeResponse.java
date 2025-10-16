package com.wellness.identity.org.service.dto;
public record MeResponse(UserDto user, OrgDto org, boolean isMember) {}
