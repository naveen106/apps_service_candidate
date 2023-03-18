package com.koinworx.candidate.service;

import com.koinworx.candidate.model.EmpAddress;
import com.koinworx.candidate.model.EmpEmergencyContact;
import com.koinworx.candidate.model.EmployeeDetails;

import java.io.IOException;
import java.util.List;


public interface EmployeeDetailService {

        public EmployeeDetails addOrUpdateEmpDetail(EmployeeDetails employeeDetails) throws IOException;
        public List<EmployeeDetails> getEmpDetail();
       public EmployeeDetails getEmpDetail(String id);
        public String getCurrentDate();
        public void updateEmpDetail(EmployeeDetails employeeDetails);
       public void deleteEmpDetail(EmployeeDetails employeeDetails);
       public List<EmployeeDetails> getEmpDetailEmpId(String employeeId);
}
