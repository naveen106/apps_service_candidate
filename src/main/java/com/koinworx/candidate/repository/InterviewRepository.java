package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.Interview;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface InterviewRepository extends MongoRepository<Interview,String> {
}
