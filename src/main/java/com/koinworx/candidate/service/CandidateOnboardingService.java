package com.koinworx.candidate.service;

import com.koinworx.candidate.model.CandidateOnboarding;

public interface CandidateOnboardingService {
  CandidateOnboarding save(CandidateOnboarding co);
  boolean submit(CandidateOnboarding co);
  
  
}
