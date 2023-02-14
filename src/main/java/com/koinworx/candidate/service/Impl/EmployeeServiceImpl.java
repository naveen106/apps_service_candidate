package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Employee;
import com.koinworx.candidate.repository.EmployeeRepository;
import com.koinworx.candidate.service.EmployeeService;
import com.koinworx.candidate.service.GenericModuleRestClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    MongoTemplate mongoTemplate;
    @Autowired
    GenericModuleRestClient genericModuleRestClient;
    @Autowired
    private MongoOperations mongoOperations;

    @Override
    public Employee saveEmployee(Employee employee) {
        final String className = employee.getClass().getSimpleName();
        String finalId = genericModuleRestClient.generateId(className);
        if (finalId != null) {
            employee.setId(finalId);
            return employeeRepository.save(employee);
        }
        return null;
    }

    @Override
    public List<Employee> getEmployee() {
        Query query = new Query(Criteria.where("deleted").is(false));
        List<Employee> employeeList = mongoTemplate.find(query, Employee.class);
        return employeeList;
    }

    @Override
    public Employee getEmployee(String id) {
        Optional<Employee> findById = employeeRepository.findById(id);

        if (findById.isPresent()) {
            Employee employeeEntity = findById.get();
            if (employeeEntity.getDeleted() == false)
                return employeeEntity;
        }
        return null;
    }

    @Override
    public void deleteEmployee(Employee employee) {
        Query query = new Query(Criteria.where("id").is(employee.getId()));
        Employee employee1 = mongoOperations.findOne(query, Employee.class);
        if (employee1 != null) {
            employee1.setDeleted(true);
            employeeRepository.save(employee1);
        }

    }

    @Override
    public Employee updateEmployee(Employee employee) {
        if (employee == null) return null;
        if (employeeRepository.findByIdAndDeletedFalse(employee.getId()) != null)
            return mongoTemplate.save(employee);
        return null;
    }
}




