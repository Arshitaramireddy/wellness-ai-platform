package com.wellness.habits.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class HabitsServiceApplication {
  public static void main(String[] args) { SpringApplication.run(HabitsServiceApplication.class, args); }

  @GetMapping("/health")
  public String health() { return "OK"; }
}
