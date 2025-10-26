package com.wellness.identity.org.service.controller;

import com.wellness.identity.org.service.dto.*;
import com.wellness.identity.org.service.service.IdentityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/identity")
@RequiredArgsConstructor
@Validated
public class IdentityController {
  private final IdentityService svc;

  // ---- Auth (public) ----
  @PostMapping(value="/auth/register", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
  public AuthResponse register(@Valid @RequestBody RegisterRequest req) {
    return svc.register(req);
  }

  @PostMapping(value="/auth/login",    consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
  public AuthResponse login(@Valid @RequestBody LoginRequest req) {
    return svc.login(req);
  }

  // ---- Me / WhoAmI (secured) ----
  @GetMapping(value="/me", produces = MediaType.APPLICATION_JSON_VALUE)
  public MeResponse me(@AuthenticationPrincipal Jwt jwt) {
    String userId = jwt.getSubject();                  // "sub"
    String orgId  = jwt.getClaimAsString("orgId");     // may be null
    return svc.me(orgId == null ? "acme" : orgId, userId);
  }

  @GetMapping(value="/whoami", produces = MediaType.TEXT_PLAIN_VALUE)
  public String whoami(@AuthenticationPrincipal Jwt jwt) {
    String userId = jwt.getSubject();
    String orgId  = jwt.getClaimAsString("orgId");
    return userId + "@" + (orgId == null ? "acme" : orgId);
  }

  // ---- Org/User (secured) ----
  @PostMapping(value="/orgs", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
  public OrgDto upsertOrg(@RequestBody CreateOrgRequest req) {
    var t = svc.upsertOrg(req.id(), req.name());
    return new OrgDto(t.getId(), t.getName());
  }

  @PostMapping(value="/users", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
  public UserDto upsertUser(@RequestBody UpsertUserRequest req) {
    var u = svc.upsertUser(req.userId(), req.displayName(), req.email());
    return new UserDto(u.getId(), u.getDisplayName(), u.getEmailNorm(), u.getStatus());
  }

  @PostMapping(value="/orgs/{orgId}/users", consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<Void> linkUser(@PathVariable String orgId, @RequestBody UpsertUserRequest req) {
    svc.linkUserToOrg(orgId, req.userId(), req.roles());
    return ResponseEntity.ok().build();
  }
}
