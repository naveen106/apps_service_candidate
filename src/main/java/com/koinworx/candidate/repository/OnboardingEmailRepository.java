package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.OnboardingEmail;
import org.springframework.data.mongodb.core.MongoAction;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OnboardingEmailRepository extends MongoRepository<OnboardingEmail, String> {
}
