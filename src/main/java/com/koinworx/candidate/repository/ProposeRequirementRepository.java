package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.ProposeRequirement;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProposeRequirementRepository extends MongoRepository<ProposeRequirement,String> {
}
