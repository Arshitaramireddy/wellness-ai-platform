package com.wellness.graphql.resolvers;

import com.wellness.graphql.adapters.ProfilesClient;
import com.wellness.graphql.model.Profile;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Controller
public class ProfileQueryResolver {
  private final ProfilesClient client;
  public ProfileQueryResolver(ProfilesClient client){ this.client = client; }

  @QueryMapping
  public Mono<Profile> profile(@Argument String userId, ServerWebExchange exchange) {
    String org = exchange.getRequest().getHeaders().getFirst("x-org");
    return client.get(org, userId);
  }
}
