package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.Department;
import com.koinworx.candidate.model.Designation;
import com.koinworx.candidate.model.EmploymentStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EmploymentStatusRepository extends MongoRepository<EmploymentStatus,String> {
    List<EmploymentStatus> findByDeletedFalse();

    EmploymentStatus findByIdAndDeletedFalse(String id);


}
