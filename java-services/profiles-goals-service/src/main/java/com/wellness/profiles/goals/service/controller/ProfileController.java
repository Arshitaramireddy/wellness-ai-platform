package com.wellness.profiles.goals.service.controller;

import java.util.Map;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/profiles")
public class ProfileController {
  @GetMapping(value="/{userId}", produces=MediaType.APPLICATION_JSON_VALUE)
  public Map<String,Object> get(@PathVariable String userId, @RequestHeader(value="x-org",required=false) String org){
    return Map.of("userId", userId, "gender","female","pronouns","she/her","heightCm",165,"weightKg",60.5,"activityLevel","moderate");
  }
}
