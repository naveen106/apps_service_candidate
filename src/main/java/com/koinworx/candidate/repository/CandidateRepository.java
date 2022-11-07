package com.koinworx.candidate.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.koinworx.candidate.model.Candidate;

public interface CandidateRepository extends MongoRepository<Candidate, String> {

}
