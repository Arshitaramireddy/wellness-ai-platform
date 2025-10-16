package com.wellness.graphql.adapters;

import com.wellness.graphql.model.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class ProfilesClient {
  private final WebClient web = WebClient.create("http://localhost:8081");

  public Mono<Profile> get(String org, String userId) {
    return web.get().uri("/profiles/{userId}", userId)
      .header("x-org", org == null ? "acme" : org)
      .retrieve()
      .bodyToMono(Profile.class);
  }
}
