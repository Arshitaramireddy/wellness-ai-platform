package com.wellness.identity.org.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@EnableDiscoveryClient
public class IdentityOrgServiceApplication {
  public static void main(String[] args) {
    SpringApplication.run(IdentityOrgServiceApplication.class, args); }

  @GetMapping("/health")
  public String health() { return "OK"; }
}


