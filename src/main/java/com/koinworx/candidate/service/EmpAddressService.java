package com.koinworx.candidate.service;

import com.koinworx.candidate.model.EmpAddress;
import com.koinworx.candidate.model.EmployeeDetails;

import java.util.ArrayList;
import java.util.List;

public interface EmpAddressService {
         public EmpAddress saveEmpAddress(EmpAddress empAddress);
    public List<EmpAddress> getEmpAddress();

    public EmpAddress getEmpAddress(String id);

    public String getCurrentDate();
    public void updateEmpAddress(EmpAddress empAddress);
    public void deleteEmpAddress(EmpAddress empAddress);

}
