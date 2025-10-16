package com.wellness.identity.org.service.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

/** DEV ONLY: Accepts "Authorization: Bearer dev-<userId>:<orgId>".
 * Defaults to userId=u1, orgId=acme if missing. */
@Component
@Order(0)
public class DevAuthFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        String auth = req.getHeader("Authorization");
        String org = req.getHeader("x-org");
        String user = req.getHeader("X-User-Id");

        if (org == null || org.isBlank()) org = "acme";
        if (user == null || user.isBlank()) user = "u1";

        if (auth != null && auth.startsWith("Bearer dev-")) {
            String token = auth.substring("Bearer dev-".length()).trim();
            String[] parts = token.split(":", 2);
            if (parts.length >= 1 && !parts[0].isBlank()) user = parts[0];
            if (parts.length == 2 && !parts[1].isBlank()) org = parts[1];
        }

        req.setAttribute("orgId", org);
        req.setAttribute("userId", user);
        chain.doFilter(req, res);
    }
}
