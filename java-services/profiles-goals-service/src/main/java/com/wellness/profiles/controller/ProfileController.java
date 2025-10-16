package com.wellness.profiles.controller;

import java.util.Map;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profiles")
public class ProfileController {

  @GetMapping(value = "/{userId}", produces = MediaType.APPLICATION_JSON_VALUE)
  public Map<String, Object> getProfile(@PathVariable String userId,
                                        @RequestHeader(value = "x-org", required = false) String org) {
    // Mock response; replace with DAO later
    return Map.of(
      "userId", userId,
      "gender", "female",
      "pronouns", "she/her",
      "heightCm", 165,
      "weightKg", 60.5,
      "activityLevel", "moderate"
    );
  }
}
