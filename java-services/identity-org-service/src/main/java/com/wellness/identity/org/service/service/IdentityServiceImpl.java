package com.wellness.identity.org.service.service;

import com.wellness.identity.org.service.domain.entity.*;
import com.wellness.identity.org.service.dto.*;
import com.wellness.identity.org.service.repo.AuthUserRepository;
import com.wellness.identity.org.service.repo.IdentityRepository;
import com.wellness.identity.org.service.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;  // <-- add this import

import java.time.Instant;
import java.util.Locale;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class IdentityServiceImpl implements IdentityService {

    private static final String DEFAULT_ORG = "acme";

    private final IdentityRepository repo;
    private final AuthUserRepository authRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    // ---------- identity (org/user) ----------
    @Override
    public Tenant upsertOrg(String id, String name) {
        return repo.findOrg(id).orElseGet(() -> {
            Tenant t = Tenant.builder().id(id).name(name).createdAt(Instant.now()).build();
            repo.createOrg(t);
            return t;
        });
    }

    @Override
    public User upsertUser(String userId, String displayName, String email) {
        String emailNorm = email == null ? null : email.toLowerCase(Locale.ROOT);
        User u = User.builder()
                .id(userId).displayName(displayName).emailNorm(emailNorm)
                .status("active").createdAt(Instant.now())
                .build();
        repo.upsertUser(u);
        return u;
    }

    @Override
    public OrgUser linkUserToOrg(String orgId, String userId, String roles) {
        OrgUser ou = OrgUser.builder()
                .orgId(orgId).userId(userId).roles(roles == null ? "user" : roles)
                .build();
        repo.addMembership(ou);
        return ou;
    }

    @Override
    public MeResponse me(String orgId, String userId) {
        var org  = repo.findOrg(orgId).orElse(null);
        var user = repo.findUser(userId).orElse(null);
        boolean isMember = repo.isMember(orgId, userId);
        return new MeResponse(
                user == null ? null : new UserDto(user.getId(), user.getDisplayName(), user.getEmailNorm(), user.getStatus()),
                org  == null ? null : new OrgDto(org.getId(), org.getName()),
                isMember
        );
    }

    // ---------- helpers ----------
    /** Ensure a logical user exists (id = lowercased email) and return it. */
    private User ensureLogicalUser(String emailNorm, String displayName) {
        return repo.findUser(emailNorm).orElseGet(() -> {
            User u = User.builder()
                    .id(emailNorm)
                    .displayName(displayName == null ? emailNorm : displayName)
                    .emailNorm(emailNorm)
                    .status("active")
                    .createdAt(Instant.now())
                    .build();
            repo.upsertUser(u);
            return u;
        });
    }

    /** Ensure membership exists; create only if missing. */
    private void ensureMembership(String orgId, String userId, String roles) {
        if (!repo.isMember(orgId, userId)) {
            repo.addMembership(OrgUser.builder()
                    .orgId(orgId)
                    .userId(userId)
                    .roles(roles == null ? "user" : roles)
                    .build());
        }
    }

    /** Ensure default tenant exists (idempotent). */
    private void ensureDefaultOrg() {
        repo.findOrg(DEFAULT_ORG).orElseGet(() -> {
            Tenant t = Tenant.builder()
                    .id(DEFAULT_ORG)
                    .name("Acme Inc")
                    .createdAt(Instant.now())
                    .build();
            repo.createOrg(t);
            return t;
        });
    }

    // ---------- auth (register/login) ----------
    @Override
    @Transactional
    public AuthResponse register(RegisterRequest req) {
        final String emailNorm = req.getEmail().toLowerCase(Locale.ROOT);

        // Upsert auth account (idempotent)
        var auth = authRepo.findByEmail(emailNorm).orElseGet(() -> {
            AuthUser au = new AuthUser();
            au.setEmail(emailNorm);
            au.setPassword(encoder.encode(req.getPassword()));
            au.setFullName(req.getFullName());
            return authRepo.save(au);
        });

        // Make sure platform side is consistent
        ensureDefaultOrg();
        var user = ensureLogicalUser(emailNorm, auth.getFullName() != null ? auth.getFullName() : req.getFullName());
        ensureMembership(DEFAULT_ORG, user.getId(), "user");

        // Issue JWT (include org)
        return jwt.issueBearer(emailNorm, Map.of("orgId", DEFAULT_ORG));
    }

    @Override
    @Transactional
    public AuthResponse login(LoginRequest req) {
        final String emailNorm = req.getEmail().toLowerCase(Locale.ROOT);

        var au = authRepo.findByEmail(emailNorm)
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!encoder.matches(req.getPassword(), au.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        // Keep platform side consistent
        ensureDefaultOrg();
        var user = ensureLogicalUser(emailNorm, au.getFullName());
        ensureMembership(DEFAULT_ORG, user.getId(), "user");

        return jwt.issueBearer(emailNorm, Map.of("orgId", DEFAULT_ORG));
    }
}
