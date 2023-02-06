package com.koinworx.candidate.service;

import com.koinworx.candidate.model.ID_Generator;

import java.util.Set;

public interface Id_GeneratorService {
  Set<String> getAllFieldNames();
  
  ID_Generator addIdGenerator(ID_Generator id_generator);
  
  ID_Generator updateIdGenerator(ID_Generator id_generator);
  
  void deleteIdGenerator(String id);
  
  ID_Generator findByFieldName(String fieldName);
  
  
  String generateId(String fieldName);
}
