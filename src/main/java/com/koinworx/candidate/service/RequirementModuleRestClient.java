package com.koinworx.candidate.service;

import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

public class RequirementModuleRestClient {
  private final String baseUrl = "http://localhost:8181/requirement";
  private final WebClient webClient = WebClient.create(baseUrl);
  
  public Object retreiveRequirementsByIds(List<String> idList){
    return webClient.post()
        .uri("/getByIds")
        .body(BodyInserters.fromPublisher(Mono.just(idList), List.class))
        .retrieve()
        .bodyToFlux(Object.class)
        .subscribe();
  }
  
}
