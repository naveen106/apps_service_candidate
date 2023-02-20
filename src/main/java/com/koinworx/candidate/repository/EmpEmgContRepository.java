package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.EmpEmergencyContact;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpEmgContRepository extends MongoRepository<EmpEmergencyContact,String> {

}
