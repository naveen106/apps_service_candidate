package com.koinworx.candidate.service;

import com.koinworx.candidate.model.Requirement;

import java.util.List;

public interface RequirementModuleRestClientService {
  List<Requirement> retrieveRequirementsByName(String name);
}
