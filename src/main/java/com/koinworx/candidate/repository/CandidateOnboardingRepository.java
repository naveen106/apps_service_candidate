package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.CandidateOnboarding;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CandidateOnboardingRepository extends MongoRepository<CandidateOnboarding, String> {
}
