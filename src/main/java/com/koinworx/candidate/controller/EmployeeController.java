package com.koinworx.candidate.controller;


import com.koinworx.candidate.model.Employee;
import com.koinworx.candidate.repository.EmployeeRepository;
import com.koinworx.candidate.repository.EmploymentStatusRepository;
import com.koinworx.candidate.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001","http://localhost:3002","http://localhost:3003"})
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeRepository employeeRepository;
    @Autowired
    EmployeeService employeeService;
    @Autowired
    EmploymentStatusRepository employmentStatusRepository;

    @PostMapping("/add")
    public Employee saveEmployee(@Valid @RequestBody Employee employee)
    {
        return employeeService.saveEmployee(employee);
    }
    @GetMapping("/list")
    public List<Employee> getEmployee(){
        return employeeService.getEmployee();
    }
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable("id") String id) {
        return employeeService.getEmployee(id);
    }
    @DeleteMapping("/delete")
    @ResponseBody
    public String deleteEmployee(@RequestBody Employee employee) {
        if (employee == null) {
            return "Employee can not be null";
        }
        if (employee.getId() == null) {
            return "Employee id can not be null";
        }
        employeeService.deleteEmployee(employee);
        return "Employee deleted successfully";

    }
    @PutMapping("/update")
    @ResponseBody
    public String updateEmployee(@RequestBody Employee employee)
    {
        if (employee == null) {
            return "Employee can not be null";
        }
        if (employee.getId() == null) {
            return "Employee id can not be null";
        }
        employeeService.updateEmployee(employee);
        return "Employee updated successfully";
    }
}



