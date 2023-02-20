package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.EmpAddress;
import com.koinworx.candidate.model.EmpEmergencyContact;
import com.koinworx.candidate.repository.EmpAddressRepository;
import com.koinworx.candidate.repository.EmpEmgContRepository;
import com.koinworx.candidate.service.EmpAddressService;
import com.koinworx.candidate.service.EmpEmgContService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;


@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001","http://localhost:3002","http://localhost:3003"})
@RequestMapping("/empEmgCont")
public class EmpEmgContController {
        @Autowired
        private EmpEmgContService empEmgContService;
        @Autowired
        private EmpEmgContRepository empEmgContRepository;

        @PostMapping("/add")
        public EmpEmergencyContact saveEmpEmgCont(@RequestBody @Valid EmpEmergencyContact empEmergencyContact) {
            empEmergencyContact.setCreatedDate(empEmgContService.getCurrentDate());
            return	 empEmgContService.saveEmpEmgCont(empEmergencyContact);

        }

        @GetMapping("/list")
        public List<EmpEmergencyContact> getEmpEmgCont() {return empEmgContService.getEmpEmgCont();}

        @GetMapping("/{id}")
        public EmpEmergencyContact getEmpEmgCont(@PathVariable("id") String id) {
            return empEmgContService.getEmpEmgCont(id);
        }
        @PutMapping("/update")
        @ResponseBody
        public String updateEmpEmgCont(@RequestBody EmpEmergencyContact empEmergencyContact) {
            if (empEmergencyContact == null) {
                return "Employee Emergency Contact can not be null";
            }
            if (empEmergencyContact.getId() == null) {
                return "Employee Emergency Contact id can not be null";
            }
            empEmgContService.updateEmpEmgCont(empEmergencyContact);
            return "Employee Emergency Contact updated successfully";

        }
        @DeleteMapping("/delete")
        @ResponseBody
        public String deleteEmpEmgCont(@RequestBody EmpEmergencyContact empEmergencyContact){
            if (empEmergencyContact == null) {
                return "Employee Emergency Contact can not be null";
            }
            if (empEmergencyContact.getId() == null) {
                return "Employee Emergency Contact id can not be null";
            }
            empEmgContService.deleteEmpEmgCont(empEmergencyContact);
            return "Employee Emergency Contact deleted successfully";

        }
}
