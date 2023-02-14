package com.koinworx.candidate.service;

import com.koinworx.candidate.model.Employee;

import java.util.List;

public interface EmployeeService {
    //Logger logger = LoggerFactory.getLogger(EmployeeService.class);
    public Employee saveEmployee(Employee employee);
    void deleteEmployee(Employee employee);
    Employee updateEmployee(Employee employee);
   List<Employee> getEmployee();
   public Employee getEmployee(String id);

}
