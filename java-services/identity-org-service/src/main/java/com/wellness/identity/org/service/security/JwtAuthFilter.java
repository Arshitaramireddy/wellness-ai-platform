package com.wellness.identity.org.service.security;

import com.nimbusds.jwt.SignedJWT;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.crypto.MACVerifier;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.text.ParseException;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;

/**
 * Authenticates incoming requests using Bearer JWT.
 * Sets request attributes "userId" and "orgId" for downstream controllers.
 */
@Component
@Order(0)
public class JwtAuthFilter extends OncePerRequestFilter {

    private final byte[] key;
    private static final String BEARER = "Bearer ";

    public JwtAuthFilter(@Value("${auth.jwt.hs256SecretB64}") String secretB64) {
        this.key = Base64.getDecoder().decode(secretB64);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {

        String auth = req.getHeader("Authorization");

        if (auth != null && auth.startsWith(BEARER)) {
            String token = auth.substring(BEARER.length()).trim();

            try {
                SignedJWT jwt = SignedJWT.parse(token);

                // Verify signature
                if (!jwt.verify(new MACVerifier(key))) {
                    res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid token signature");
                    return;
                }

                // Expiration and validity check
                Date now = Date.from(Instant.now());
                Date exp = jwt.getJWTClaimsSet().getExpirationTime();
                if (exp != null && now.after(exp)) {
                    res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token expired");
                    return;
                }

                // Extract claims
                String userId = jwt.getJWTClaimsSet().getSubject();
                String orgId = (String) jwt.getJWTClaimsSet().getClaim("org");

                if (userId == null || orgId == null) {
                    res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing required claims");
                    return;
                }

                // Attach to request (available for controllers)
                req.setAttribute("userId", userId);
                req.setAttribute("orgId", orgId);

            } catch (ParseException | JOSEException e) {
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Malformed or invalid JWT");
                return;
            }
        }

        chain.doFilter(req, res);
    }
}

