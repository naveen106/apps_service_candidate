package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.EmploymentType;
import com.koinworx.candidate.repository.EmploymentTypeRepository;
import com.koinworx.candidate.service.EmploymentTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001","http://localhost:3002","http://localhost:3003"})
@RequestMapping("/candidate/employee/employmentType")
public class EmploymentTypeController {
    @Autowired
    EmploymentTypeRepository employmentTypeRepository;
    @Autowired
    EmploymentTypeService employmentTypeService;
    @GetMapping("/list")
    public List<EmploymentType> getAllEmploymentType(){
        return employmentTypeRepository.findByDeletedFalse();
    }

    @GetMapping("/{id}")
    public EmploymentType getEmploymentType(@PathVariable("id") String id){
        return employmentTypeRepository.findByIdAndDeletedFalse(id);
    }

    @DeleteMapping("/remove/{id}")
    public void deleteEmploymentType(@PathVariable("id") String id){
        employmentTypeService.deleteEmploymentType(id);
    }

    @PostMapping("/add")
    public void addEmploymentType(@RequestBody EmploymentType employmentType){
        employmentTypeService.addEmploymentType(employmentType);
    }
    @PutMapping("/update")
    public String updateEmploymentType(@RequestBody EmploymentType employmentType){
        if (employmentType == null) {
            return "EmploymentType can not be null";
        }
        if (employmentType.getId() == null) {
            return "EmploymentType id can not be null";
        }
        employmentTypeService.updateEmploymentType(employmentType);
        return "EmploymentType updated successfully";
    }


}
