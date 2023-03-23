package com.koinworx.candidate.service;

import com.koinworx.candidate.model.Employee;
import com.koinworx.candidate.model.EmploymentStatus;
import com.koinworx.candidate.model.EmploymentType;

import java.util.List;

public interface EmployeeService {
    //Logger logger = LoggerFactory.getLogger(EmployeeService.class);
    public Employee saveEmployee(Employee employee);
    void deleteEmployee(Employee employee);
    Employee updateEmployee(Employee employee);
   List<Employee> getEmployee();
   public Employee getEmployee(String id);
   List<Employee> search(String id, String firstName, String lastName, String joiningDate,String status,String employmentType);
    Employee getEmployeeSeqId(Employee employee);
}
