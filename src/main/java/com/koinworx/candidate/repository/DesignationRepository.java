package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.Department;
import com.koinworx.candidate.model.Designation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DesignationRepository extends MongoRepository<Designation,String> {
    List<Designation> findByDeletedFalse();

    Designation findByIdAndDeletedFalse(String id);
}
