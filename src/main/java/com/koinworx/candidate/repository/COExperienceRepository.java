package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.COExperience;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository public interface COExperienceRepository extends MongoRepository<COExperience, String> {
}
