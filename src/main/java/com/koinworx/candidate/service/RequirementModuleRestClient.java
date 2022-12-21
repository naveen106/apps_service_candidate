package com.koinworx.candidate.service;

import com.koinworx.candidate.model.Requirement;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
@Service
public class RequirementModuleRestClient {
  private final String baseUrl = "http://localhost:8181/requirement";
  private final WebClient webClient = WebClient.create(baseUrl);
  
  public List<Requirement> retreiveRequirementsByName(String name){
    return webClient.get()
        .uri("/getByReqName",name)
        .retrieve()
        .bodyToFlux(Requirement.class)
        .collectList()
        .block();
  }
  
}
