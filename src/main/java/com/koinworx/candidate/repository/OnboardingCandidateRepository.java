package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.OnboardingCandidate;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OnboardingCandidateRepository extends MongoRepository<OnboardingCandidate,String> {
}
