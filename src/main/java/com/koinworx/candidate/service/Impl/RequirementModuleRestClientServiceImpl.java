package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.ProposeCandidate;
import com.koinworx.candidate.model.Requirement;
import com.koinworx.candidate.service.RequirementModuleRestClientService;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class RequirementModuleRestClientServiceImpl implements RequirementModuleRestClientService {
  
  private final String baseUrl = "http://koinworxRequirement:8080/requirement";
  private final WebClient webClient = WebClient.create(baseUrl);
  
  public List<Requirement> retrieveRequirementsByName(String name){
//    Map<String, String> pathVariables = new HashMap<>();
//    pathVariables.put("requirementName", requirementName);
    
    return webClient.get()
        .uri("/getByReqName/{name}",name)
        .retrieve()
        .bodyToFlux(Requirement.class)
        .collectList()
        .block();
  }
  
  @Override
  public List<ProposeCandidate> getAllProposedCandidatesByName(String candidateName) {
    return webClient.get()
        .uri("/proposed/candidate/{firstName}",candidateName)
        .retrieve()
        .bodyToFlux(ProposeCandidate.class)
        .collectList()
        .block();
  }
  
  @Override
  public List<ProposeCandidate> getProposeCandidate(String candidateId) {
    return webClient.get()
        .uri("/proposed/searchBy/{candidateId}",candidateId)
        .retrieve()
        .bodyToFlux(ProposeCandidate.class)
        .collectList()
        .block();
  }
  @Override
    public List<Requirement> findByReqId(String requirementId){
      return webClient.get()
              .uri("/{id}",requirementId)
              .retrieve()
              .bodyToFlux(Requirement.class)
              .collectList()
              .block();
  }
}
