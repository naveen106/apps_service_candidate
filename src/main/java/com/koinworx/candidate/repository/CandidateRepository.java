package com.koinworx.candidate.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.koinworx.candidate.model.Candidate;

import java.util.List;
import java.util.Optional;

public interface CandidateRepository extends MongoRepository<Candidate, String> {

}
