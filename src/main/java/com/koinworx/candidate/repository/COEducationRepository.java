package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.COEducation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository public interface COEducationRepository extends MongoRepository<COEducation, String> {
}
