package com.koinworx.candidate.service;

import com.koinworx.candidate.model.Requirement;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RequirementModuleRestClient {
  private final String baseUrl = "http://koinworx_requirement:8080/requirement";
  private final WebClient webClient = WebClient.create(baseUrl);
  
  public List<Requirement> retreiveRequirementsByName(String name){
//    Map<String, String> pathVariables = new HashMap<>();
//    pathVariables.put("requirementName", requirementName);
    
    return webClient.get()
        .uri("/getByReqName/{name}",name)
        .retrieve()
        .bodyToFlux(Requirement.class)
        .collectList()
        .block();
  }
  
}
