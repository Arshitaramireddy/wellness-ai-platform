package com.wellness.identity.org.service.controller;

import com.wellness.identity.org.service.dto.*;
import com.wellness.identity.org.service.service.IdentityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/identity")
@RequiredArgsConstructor
public class IdentityController {

  private final IdentityService svc;

  @GetMapping(value="/whoami", produces = MediaType.TEXT_PLAIN_VALUE)
  public String whoami(@RequestAttribute("userId") String userId,
                       @RequestAttribute("orgId") String orgId) {
    return userId + "@" + orgId;
  }

  @GetMapping(value="/me", produces = MediaType.APPLICATION_JSON_VALUE)
  public MeResponse me(@RequestAttribute("userId") String userId,
                       @RequestAttribute("orgId") String orgId) {
    return svc.me(orgId, userId);
  }

  @PostMapping("/register")
  public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
    return ResponseEntity.ok(svc.register(req));
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody LoginRequest req) {
    return ResponseEntity.ok(svc.login(req));
  }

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
