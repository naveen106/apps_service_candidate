package com.koinworx.candidate.service;

import com.koinworx.candidate.model.EmpAddress;
import com.koinworx.candidate.model.EmpEmergencyContact;

import java.util.List;

public interface EmpEmgContService {
    public EmpEmergencyContact saveEmpEmgCont(EmpEmergencyContact empEmergencyContact);
    public List<EmpEmergencyContact> getEmpEmgCont();

    public EmpEmergencyContact getEmpEmgCont(String id);

    public String getCurrentDate();
    public void updateEmpEmgCont(EmpEmergencyContact empEmergencyContact);
    public void deleteEmpEmgCont(EmpEmergencyContact empEmergencyContact);
}
