package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.Department;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DepartmentRepository extends MongoRepository<Department,String> {
    List<Department> findByDeletedFalse();

    Department findByIdAndDeletedFalse(String id);
}
