package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.Department;
import com.koinworx.candidate.model.EmploymentStatus;
import com.koinworx.candidate.model.EmploymentType;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EmploymentTypeRepository extends MongoRepository<EmploymentType,String> {
    List<EmploymentType> findByDeletedFalse();

    EmploymentType findByIdAndDeletedFalse(String id);
}
