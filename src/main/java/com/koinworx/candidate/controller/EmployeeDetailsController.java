package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.EmployeeDetails;
import com.koinworx.candidate.repository.EmployeeDetailRepository;
import com.koinworx.candidate.service.EmpAddressService;
import com.koinworx.candidate.service.EmployeeDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;
@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001","http://localhost:3002","http://localhost:3003"})
@RequestMapping("/candidate/employeeDetails")
public class EmployeeDetailsController {

    @Autowired
    EmployeeDetailRepository employeeDetailRepository;
    @Autowired
    EmployeeDetailService employeeDetailService;
    @Autowired
    EmpAddressService empAddressService;

    @PostMapping("/add")
    public EmployeeDetails addOrUpdateEmpDetail(@Valid @RequestBody EmployeeDetails employeeDetails) throws IOException {
        employeeDetails.setCreatedDate(employeeDetailService.getCurrentDate());
        return employeeDetailService.addOrUpdateEmpDetail(employeeDetails);

    }
    @GetMapping("/getById/{id}")
    public EmployeeDetails getEmpDetailById(@PathVariable("id") String id) {

        return employeeDetailRepository.findByIdAndDeletedFalse(id);
    }

    @GetMapping("/list")
    public List<EmployeeDetails> getEmpDetail() {return employeeDetailService.getEmpDetail();}

    @GetMapping("/{id}")
    public EmployeeDetails getEmpDetail(@PathVariable("id") String id) {
        return employeeDetailService.getEmpDetail(id);
    }
    @PutMapping("/update")
    @ResponseBody
    public String updateEmpDetail(@RequestBody EmployeeDetails employeeDetails) {
        if (employeeDetails == null) {
            return "Employee Details can not be null";
        }
        if (employeeDetails.getId() == null) {
            return "Employee Detail id can not be null";
        }
        employeeDetailService.updateEmpDetail(employeeDetails);
        return "Employee Detail updated successfully";

    }
    @DeleteMapping("/delete")
    @ResponseBody
    public String deleteEmpDetail(@RequestBody EmployeeDetails employeeDetails){
        if (employeeDetails == null) {
            return "Employee Detail can not be null";
        }
        if (employeeDetails.getId() == null) {
            return "Employee Detail id can not be null";
        }
        employeeDetailService.deleteEmpDetail(employeeDetails);
        return "Employee Detail deleted successfully";

    }
}