package com.wellness.identity.org.service.security;

import com.wellness.identity.org.service.dto.AuthResponse;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Date;
import java.util.Map;

@Component
public class JwtService {
    private final byte[] secret;          // HS256 key bytes (decoded from Base64)
    private final long ttlSeconds;        // token lifetime in seconds
    private final String issuer;          // token issuer

    public JwtService(
            @Value("${security.jwt.secret}") String secretB64,
            @Value("${security.jwt.exp-seconds:3600}") long ttlSeconds,
            @Value("${security.jwt.issuer:wellness-identity}") String issuer
    ) {
        this.secret = Decoders.BASE64.decode(secretB64);
        this.ttlSeconds = ttlSeconds;
        this.issuer = issuer;
    }

    public String issue(String subject, Map<String,Object> claims) {
        Instant now = Instant.now();
        return Jwts.builder()
                .setHeaderParam("typ", "JWT")
                .setClaims(claims)
                .setSubject(subject)
                .setIssuer(issuer)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusSeconds(ttlSeconds)))
                .signWith(Keys.hmacShaKeyFor(secret), SignatureAlgorithm.HS256)
                .compact();
    }

    public AuthResponse issueBearer(String subject, Map<String, Object> claims) {
        return AuthResponse.bearer(issue(subject, claims), ttlSeconds);
    }
}