package com.koinworx.candidate.service;

import com.koinworx.candidate.helper.ProposeCandidate;
import com.koinworx.candidate.model.Requirement;

import java.util.List;

public interface RequirementModuleRestClientService {
  List<Requirement> retrieveRequirementsByName(String name);
  
  List<ProposeCandidate> getAllProposedCandidatesByName(String candidateName);
  
  List<ProposeCandidate> getProposeCandidate(String candidateid);
  
  List<String> getModelPackageClassesList();
}
