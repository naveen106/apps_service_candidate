package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.helper.ProposeCandidate;
import com.koinworx.candidate.model.Requirement;
import com.koinworx.candidate.service.RequirementModuleRestClientService;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class RequirementModuleRestClientServiceImpl implements RequirementModuleRestClientService {
  
  private final String baseUrl = "http://koinworxRequirement:8080";
  private final WebClient webClient = WebClient.create(baseUrl);
  
  public List<Requirement> retrieveRequirementsByName(String name){
//    Map<String, String> pathVariables = new HashMap<>();
//    pathVariables.put("requirementName", requirementName);
    
    return webClient.get()
        .uri("/requirement/getByReqName/{name}",name)
        .retrieve()
        .bodyToFlux(Requirement.class)
        .collectList()
        .block();
  }
  
  @Override
  public List<ProposeCandidate> getAllProposedCandidatesByName(String candidateName) {
    return webClient.get()
        .uri("/requirement/proposed/candidate/{firstName}",candidateName)
        .retrieve()
        .bodyToFlux(ProposeCandidate.class)
        .collectList()
        .block();
  }
  
  @Override
  public List<ProposeCandidate> getProposeCandidate(String candidateId) {
    return webClient.get()
        .uri("/requirement/proposed/searchBy/{candidateId}",candidateId)
        .retrieve()
        .bodyToFlux(ProposeCandidate.class)
        .collectList()
        .block();
  }
  @Override
  public List<String> getModelPackageClassesList() {
    return webClient.get()
        .uri("/idSequence/requirement/getFieldNames")
        .retrieve()
        .bodyToMono(List.class)
        .flatMapIterable(list -> (List<String>)list)
        .map(o -> o)
        .collectList().block();
        
  }
}
