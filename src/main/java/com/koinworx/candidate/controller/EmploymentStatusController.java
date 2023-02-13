package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.EmploymentStatus;
import com.koinworx.candidate.repository.EmploymentStatusRepository;
import com.koinworx.candidate.service.EmploymentStatusService;
import com.koinworx.candidate.service.Id_GeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001","http://localhost:3002","http://localhost:3003"})
@RequestMapping("/employee/employmentStatus")
public class EmploymentStatusController {
    @Autowired
    EmploymentStatusRepository employmentStatusRepository;
    @Autowired
    EmploymentStatusService employmentStatusService;
    @Autowired
    Id_GeneratorService id_generatorService;

    @GetMapping("/list")
    public List<EmploymentStatus> getAllEmploymentStatus(){
        return employmentStatusRepository.findByDeletedFalse();
    }

    @GetMapping("/{id}")
    public EmploymentStatus getEmploymentStatus(@PathVariable("id") String id){
        id_generatorService.getAllFieldNames();
        return employmentStatusRepository.findByIdAndDeletedFalse(id);
    }

    @DeleteMapping("/remove/{id}")
    public void deleteEmploymentStatus(@PathVariable("id") String id){
        employmentStatusService.deleteEmploymentStatus(id);
    }

    @PostMapping("/add")
    public void addEmploymentStatus(@RequestBody EmploymentStatus employmentStatus){
        employmentStatusService.addEmploymentStatus(employmentStatus);
    }
    @PutMapping("/update")
    public String updateEmploymentStatus(@RequestBody EmploymentStatus employmentStatus){
        if (employmentStatus == null) {
            return "EmploymentStatus can not be null";
        }
        if (employmentStatus.getId() == null) {
            return "EmploymentStatus id can not be null";
        }
        employmentStatusService.updateEmploymentStatus(employmentStatus);
        return "EmploymentStatus updated successfully";
    }
}
