package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.Department;
import com.koinworx.candidate.repository.DepartmentRepository;
import com.koinworx.candidate.service.DepartmentService;
import com.koinworx.candidate.service.Id_GeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001","http://localhost:3002","http://localhost:3003"})
@RequestMapping("/employee/department")
public class DepartmentController {
    @Autowired
    DepartmentRepository departmentRepository;
    @Autowired
    DepartmentService departmentService;
    @Autowired
    Id_GeneratorService id_generatorService;

    @GetMapping("/list")
    public List<Department> getAllDepartment(){
        return departmentRepository.findByDeletedFalse();
    }

    @GetMapping("/{id}")
    public Department getDepartment(@PathVariable("id") String id){
        return departmentRepository.findByIdAndDeletedFalse(id);
    }

    @DeleteMapping("/remove/{id}")
    public void deleteDepartment(@PathVariable("id") String id){
        departmentService.deleteDepartment(id);
    }

    @PostMapping("/add")
    public void addDepartment(@RequestBody Department department){
        departmentService.addDepartment(department);
    }
    @PutMapping("/update")
    public String updateDepartment(@RequestBody Department department){
        if (department == null) {
            return "Department can not be null";
        }
        if (department.getId() == null) {
            return "Department id can not be null";
        }
        departmentService.updateDepartment(department);
        return "Department updated successfully";
    }
}
