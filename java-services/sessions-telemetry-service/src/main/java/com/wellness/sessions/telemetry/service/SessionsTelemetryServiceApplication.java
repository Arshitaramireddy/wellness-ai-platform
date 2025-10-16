package com.wellness.sessions.telemetry.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SessionsTelemetryServiceApplication {
  public static void main(String[] args) { SpringApplication.run(SessionsTelemetryServiceApplication.class, args); }

  @GetMapping("/health")
  public String health() { return "OK"; }
}
