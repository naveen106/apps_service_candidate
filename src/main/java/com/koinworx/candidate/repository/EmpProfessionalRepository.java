package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.EmpProfessionalDetails;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpProfessionalRepository extends MongoRepository<EmpProfessionalDetails,String> {
}
