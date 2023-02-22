package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.EmpProfessionalDetails;
import com.koinworx.candidate.repository.EmpProfessionalRepository;
import com.koinworx.candidate.service.EmpProfDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001","http://localhost:3002","http://localhost:3003"})
@RequestMapping("/candidate/empProDetail")
public class EmployeeProDetailController {
    @Autowired
    private EmpProfDetailService empProfDetailService;
    @Autowired
    private EmpProfessionalRepository empProfessionalRepository;

    @PostMapping("/add")
    public EmpProfessionalDetails saveEmpProDetail(@RequestBody @Valid EmpProfessionalDetails empProfessionalDetails) {
        empProfessionalDetails.setCreatedDate(empProfDetailService.getCurrentDate());
        return	 empProfDetailService.saveEmpProDetail(empProfessionalDetails);

    }

    @GetMapping("/list")
    public List<EmpProfessionalDetails> getEmpProDetail() {return empProfDetailService.getEmpProDetail();}

    @GetMapping("/{id}")
    public EmpProfessionalDetails getEmpProDetail(@PathVariable("id") String id) {
        return empProfDetailService.getEmpProDetail(id);
    }
    @PutMapping("/update")
    @ResponseBody
    public String updateEmpProDetail(@RequestBody EmpProfessionalDetails empProfessionalDetails) {
        if (empProfessionalDetails == null) {
            return "Employee Professional Detail can not be null";
        }
        if (empProfessionalDetails.getId() == null) {
            return "Employee Professional Detail id can not be null";
        }
        empProfDetailService.updateEmpProDetail(empProfessionalDetails);
        return "Employee Professional Detail updated successfully";

    }
    @DeleteMapping("/delete")
    @ResponseBody
    public String deleteEmpAddress(@RequestBody EmpProfessionalDetails empProfessionalDetails){
        if (empProfessionalDetails == null) {
            return "Employee Professional Detail can not be null";
        }
        if (empProfessionalDetails.getId() == null) {
            return "Employee Professional Detail id can not be null";
        }
        empProfDetailService.deleteEmpProDetail(empProfessionalDetails);
        return "Employee Professional Detail deleted successfully";

    }

}
