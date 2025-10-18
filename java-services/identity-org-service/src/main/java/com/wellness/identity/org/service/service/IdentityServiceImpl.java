package com.wellness.identity.org.service.service;

import com.wellness.identity.org.service.domain.entity.OrgUser;
import com.wellness.identity.org.service.domain.entity.Tenant;
import com.wellness.identity.org.service.domain.entity.User;
import com.wellness.identity.org.service.dto.*;
import com.wellness.identity.org.service.repo.IdentityRepository;
import com.wellness.identity.org.service.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Locale;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class IdentityServiceImpl implements IdentityService {

    private final IdentityRepository repo;
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    // =========================================================
    // 1️⃣  Existing core identity CRUD
    // =========================================================
    @Override
    public Tenant upsertOrg(String id, String name) {
        return repo.findOrg(id).orElseGet(() -> {
            Tenant t = Tenant.builder()
                    .id(id)
                    .name(name)
                    .createdAt(Instant.now())
                    .build();
            repo.createOrg(t);
            return t;
        });
    }

    @Override
    public User upsertUser(String userId, String displayName, String email) {
        return repo.findUser(userId).orElseGet(() -> {
            String emailNorm = email == null ? null : email.toLowerCase(Locale.ROOT);
            User u = User.builder()
                    .id(userId)
                    .displayName(displayName)
                    .emailNorm(emailNorm)
                    .status("active")
                    .createdAt(Instant.now())
                    .build();
            repo.upsertUser(u);
            return u;
        });
    }

    @Override
    public OrgUser linkUserToOrg(String orgId, String userId, String roles) {
        OrgUser ou = OrgUser.builder()
                .orgId(orgId)
                .userId(userId)
                .roles(roles == null ? "user" : roles)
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

    // =========================================================
    // 2️⃣  New Authentication (Register / Login)
    // =========================================================

    @Override
    public Object register(RegisterRequest request) {
        if (userRepo.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setDisplayName(request.getFullName());
        user.setStatus("active");
        user.setCreatedAt(Instant.now());

        userRepo.save(user);

        return Map.of(
                "message", "User registered successfully",
                "email", user.getEmail()
        );
    }

    @Override
    public Object login(LoginRequest request) {
        User user = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        String token = jwt.generateToken(user.getEmail());
        return Map.of(
                "token", token,
                "user", user.getEmail(),
                "displayName", user.getDisplayName()
        );
    }
}
