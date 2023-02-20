package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.EmpAddress;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpAddressRepository extends MongoRepository<EmpAddress,String> {
}
