package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.Designation;
import com.koinworx.candidate.repository.DesignationRepository;
import com.koinworx.candidate.service.DesignationService;
import com.koinworx.candidate.service.Id_GeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001","http://localhost:3002","http://localhost:3003"})
@RequestMapping("/employee/designation")
public class DesignationController {
    @Autowired
    DesignationRepository designationRepository;
    @Autowired
    DesignationService designationService;
    @Autowired
    Id_GeneratorService id_generatorService;

    @GetMapping("/list")
    public List<Designation> getAllDesignation(){
        return designationRepository.findByDeletedFalse();
    }

    @GetMapping("/{id}")
    public Designation getDesignation(@PathVariable("id") String id){
        id_generatorService.getAllFieldNames();
        return designationRepository.findByIdAndDeletedFalse(id);
    }

    @DeleteMapping("/remove/{id}")
    public void deleteDesignation(@PathVariable("id") String id){
        designationService.deleteDesignation(id);
    }

    @PostMapping("/add")
    public void addDesignation(@RequestBody Designation designation){
        designationService.addDesignation(designation);
    }
    @PutMapping("/update")
    public String updateDesignation(@RequestBody Designation designation){
        if (designation == null) {
            return "Designation can not be null";
        }
        if (designation.getId() == null) {
            return "Designation id can not be null";
        }
        designationService.updateDesignation(designation);
        return "Designation updated successfully";
    }

}
