package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.Employee;
import com.koinworx.candidate.model.EmploymentStatus;
import com.koinworx.candidate.model.EmploymentType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee,String> {
    List<Employee> findByDeletedFalse();
    List<Employee> findByIdAndDeletedFalse(String id);
    List<Employee> findByFirstNameLikeIgnoreCaseAndDeletedFalse(String firstName);
    List<Employee> findByLastNameLikeIgnoreCaseAndDeletedFalse(String LastName);
    List<Employee> findByJoiningDateAndDeletedFalse(String joiningDate);
}
