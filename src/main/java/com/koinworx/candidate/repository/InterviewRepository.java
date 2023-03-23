package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.Interview;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface InterviewRepository extends MongoRepository<Interview,String> {
  List<Interview> findByDeletedFalse();
  Interview findByIdAndDeletedFalse(String id);
  
  List<Interview> findByCandidateIdAndDeletedFalse(String id);
}
