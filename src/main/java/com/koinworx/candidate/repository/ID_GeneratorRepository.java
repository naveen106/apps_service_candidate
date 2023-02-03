package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.ID_Generator;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ID_GeneratorRepository extends MongoRepository<ID_Generator, String> {
  ID_Generator findByIdAndDeletedFalse(String id);
  List<ID_Generator> findByDeletedFalse();
  
  Boolean existsByIdAndDeletedFalse(String id);
  
  ID_Generator findByFieldNameAndDeletedFalse(String fieldName);
  
  Boolean existsByFieldNameAndDeletedFalse(String fieldName);
}
