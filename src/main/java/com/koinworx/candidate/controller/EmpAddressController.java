package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.EmpAddress;
import com.koinworx.candidate.repository.EmpAddressRepository;
import com.koinworx.candidate.service.EmpAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;






@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001","http://localhost:3002","http://localhost:3003"})
@RequestMapping("/candidate/empAddress")
public class EmpAddressController {

    @Autowired
    private EmpAddressService empAddressService;
    @Autowired
    private EmpAddressRepository empAddressRepository;

    @PostMapping("/add")
    public EmpAddress saveEmpAddress(@RequestBody @Valid EmpAddress empAddress) {
        empAddress.setCreatedDate(empAddressService.getCurrentDate());
        return	 empAddressService.saveEmpAddress(empAddress);

    }

    @GetMapping("/list")
    public List<EmpAddress> getEmpAddress() {return empAddressService.getEmpAddress();}

    @GetMapping("/{id}")
    public EmpAddress getEmpAddress(@PathVariable("id") String id) {
        return empAddressService.getEmpAddress(id);
    }
    @PutMapping("/update")
    @ResponseBody
    public String updateEmpAddress(@RequestBody EmpAddress empAddress) {
        if (empAddress == null) {
            return "Employee address can not be null";
        }
        if (empAddress.getId() == null) {
            return "Employee Address id can not be null";
        }
        empAddressService.updateEmpAddress(empAddress);
        return "Employee Address updated successfully";

    }
    @DeleteMapping("/delete")
    @ResponseBody
    public String deleteEmpAddress(@RequestBody EmpAddress empAddress){
        if (empAddress == null) {
            return "Employee Address can not be null";
        }
        if (empAddress.getId() == null) {
            return "Employee Address id can not be null";
        }
        empAddressService.deleteEmpAddress(empAddress);
        return "Employee Address deleted successfully";

    }
}
