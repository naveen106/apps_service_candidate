package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.EmployeeDetails;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface EmployeeDetailRepository extends MongoRepository<EmployeeDetails,String> {

    EmployeeDetails findByIdAndDeletedFalse(String id);

}
