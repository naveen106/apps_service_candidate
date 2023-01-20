package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.CandidateOnboarding;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CandidateOnboardingRepository extends MongoRepository<CandidateOnboarding, String> {
  
  List<CandidateOnboarding> findByDeletedFalse();
  
  CandidateOnboarding findByIdAndDeletedFalse(String id);
  
  CandidateOnboarding findByCandidateIdAndDeletedFalse(String candidateId);
}
