package com.koinworx.candidate.service;

import com.koinworx.candidate.model.EmpAddress;
import com.koinworx.candidate.model.EmpProfessionalDetails;

import java.util.List;

public interface EmpProfDetailService {
    public EmpProfessionalDetails saveEmpProDetail(EmpProfessionalDetails empProfessionalDetails);
    public List<EmpProfessionalDetails> getEmpProDetail();

    public EmpProfessionalDetails getEmpProDetail(String id);

    public String getCurrentDate();
    public void updateEmpProDetail(EmpProfessionalDetails empProfessionalDetails);
    public void deleteEmpProDetail(EmpProfessionalDetails empProfessionalDetails);
}
