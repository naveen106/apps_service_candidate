package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.OnboardingCandidate;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OnboardingCandidateRepository extends MongoRepository<OnboardingCandidate,String> {
  List<OnboardingCandidate> findByDeletedFalse();
  OnboardingCandidate findByIdAndDeletedFalse(String id);
}
