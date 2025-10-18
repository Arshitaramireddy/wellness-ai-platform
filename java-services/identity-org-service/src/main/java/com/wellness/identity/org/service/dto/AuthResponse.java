package com.wellness.identity.org.service.dto;

public record AuthResponse(String accessToken, String tokenType, long expiresInSeconds) {
    public static AuthResponse bearer(String token, long expSec) {
        return new AuthResponse(token, "Bearer", expSec);
    }
}
