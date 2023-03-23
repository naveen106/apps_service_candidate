package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.helper.DropDown;
import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.Employee;
import com.koinworx.candidate.model.EmploymentStatus;
import com.koinworx.candidate.model.EmploymentType;
import com.koinworx.candidate.repository.EmployeeRepository;
import com.koinworx.candidate.repository.EmploymentStatusRepository;
import com.koinworx.candidate.repository.EmploymentTypeRepository;
import com.koinworx.candidate.service.EmployeeService;
import com.koinworx.candidate.service.GenericModuleRestClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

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
    @Autowired
    EmploymentStatusRepository employmentStatusRepository;
    @Autowired
    EmploymentTypeRepository employmentTypeRepository;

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
    @Override
    public List<Employee> search(String id, String firstName, String lastName, String joiningDate, String status, String employmentType) {
        List<Employee> employees = new ArrayList<>();
        List<EmploymentStatus> allEmpStatus = employmentStatusRepository.findAll();
        List<EmploymentType> allEmpType = employmentTypeRepository.findAll();
        List<Employee> allEmployee = employeeRepository.findAll();
        List<Employee> EmpStatusList = new ArrayList<>();
        List<Employee> EmpTypeList = new ArrayList<>();
        Map<String, EmploymentStatus> EmpStatusMap = allEmpStatus.stream()
                .collect(Collectors.toMap(EmploymentStatus::getId, Function.identity(), (v1, v2) -> v1));
        Map<String, EmploymentStatus> EStatusMap = allEmpStatus.stream()
                .collect(Collectors.toMap(EmploymentStatus::getValue, Function.identity(), (v1, v2) -> v1));
        Map<String, EmploymentType> EmpTypeMap = allEmpType.stream()
                .collect(Collectors.toMap(EmploymentType::getId, Function.identity(), (v1, v2) -> v1));
        Map<String, EmploymentType> ETypeMap = allEmpType.stream()
                .collect(Collectors.toMap(EmploymentType::getValue, Function.identity(), (v1, v2) -> v1));

        EmploymentStatus drop = null;
        drop = EStatusMap.get(status);
        EmploymentType drop1 =null;
        drop1 = ETypeMap.get(employmentType);
        if (!id.equals("unknown"))
            employees = employeeRepository.findByIdAndDeletedFalse(id);
        if (!firstName.equals("unknown")) {
            if (employees.isEmpty()) {
                employees = employeeRepository.findByFirstNameLikeIgnoreCaseAndDeletedFalse(firstName);
            } else {
                employees = employees.stream().filter(e -> e.getFirstName().equalsIgnoreCase(firstName)).collect(Collectors.toList());
            }
        }
        if (!lastName.equals("unknown")) {
            if (employees.isEmpty())
                employees = employeeRepository.findByLastNameLikeIgnoreCaseAndDeletedFalse(lastName);
            else
                employees = employees.stream().filter(e -> e.getLastName().equalsIgnoreCase(lastName)).collect(Collectors.toList());
        }
        if (!joiningDate.equals("unknown")) {
            if (employees.isEmpty())
                employees = employeeRepository.findByJoiningDateAndDeletedFalse(joiningDate);
            else
                employees = employees.stream().filter(e -> e.getJoiningDate().equalsIgnoreCase(joiningDate)).collect(Collectors.toList());
        }
        EmploymentStatus finalDrop = drop;
        if (drop != null) {
            if (!employees.isEmpty())
                EmpStatusList = employees.stream().filter(e -> e.getStatus().getId().equals(finalDrop.getId())).collect(Collectors.toList());
            else
                EmpStatusList = allEmployee.stream().filter(e -> e.getStatus().getId().equals(finalDrop.getId())).collect(Collectors.toList());
            employees = EmpStatusList;
        }
        EmploymentType finalDrop1 = drop1;
        if (drop1 != null) {
            if (!employees.isEmpty())
                EmpTypeList = employees.stream().filter(e -> e.getEmploymentType().getId().equals(finalDrop1.getId())).collect(Collectors.toList());
            else
                EmpTypeList = allEmployee.stream().filter(e -> e.getEmploymentType().getId().equals(finalDrop1.getId())).collect(Collectors.toList());
            employees = EmpTypeList;
        }
        for (Employee emp : employees) {
            emp.setStatus(EmpStatusMap.get(emp.getStatus().getId()));
            emp.setEmploymentType(EmpTypeMap.get(emp.getEmploymentType().getId()));
        }
        return employees;
    }
    @Override
    public Employee getEmployeeSeqId(Employee employee){
        final String id = genericModuleRestClient.generateId(employee.getClass().getSimpleName());
        if(id!=null) {
            employee.setId(id);
        }
        return employeeRepository.insert(employee);
    }

}






