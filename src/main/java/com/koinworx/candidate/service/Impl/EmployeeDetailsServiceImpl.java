package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;
import com.koinworx.candidate.repository.EmpAddressRepository;
import com.koinworx.candidate.repository.EmployeeDetailRepository;
import com.koinworx.candidate.service.EmployeeDetailService;
import com.koinworx.candidate.service.GenericModuleRestClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeDetailsServiceImpl implements EmployeeDetailService {

    @Autowired
    MongoOperations mongoOperations;
    @Autowired
    MongoTemplate mongoTemplate;
    @Autowired
    EmployeeDetailRepository employeeDetailRepository;

    @Autowired
    private GenericModuleRestClient genericModuleRestClientService;
    @Autowired
    private EmpAddressRepository empAddressRepository;


    @Override
    public EmployeeDetails addOrUpdateEmpDetail(EmployeeDetails employeeDetails) {
        System.out.println("...........empDetail" + employeeDetails);
        EmployeeDetails existingEmployee = employeeDetailRepository.findByIdAndDeletedFalse(employeeDetails.getId());
        if (existingEmployee != null) {
            if (employeeDetails.getEmpAddress() != null && !employeeDetails.getEmpAddress().isEmpty()) {
                if (employeeDetails.getEmpAddress().size() > 0) {
                    List<EmpAddress> existingAddresses = existingEmployee.getEmpAddress();
                    existingAddresses.add(employeeDetails.getEmpAddress().get(0));
                    employeeDetails.setEmpAddress(employeeDetails.getEmpAddress());
                    employeeDetailRepository.save(employeeDetails);
                }
            }
            if (employeeDetails.getEmpEmergencyContact() != null && !employeeDetails.getEmpEmergencyContact().isEmpty()) {
                if (employeeDetails.getEmpEmergencyContact().size() > 0) {
                    List<EmpEmergencyContact> existingContact = existingEmployee.getEmpEmergencyContact();
                    existingContact.add(employeeDetails.getEmpEmergencyContact().get(0));
                    employeeDetails.setEmpEmergencyContact(employeeDetails.getEmpEmergencyContact());
                    employeeDetailRepository.save(employeeDetails);
                }

            }
            if (employeeDetails.getEmpProfessionalDetails() != null && !employeeDetails.getEmpProfessionalDetails().isEmpty()) {
                if (employeeDetails.getEmpProfessionalDetails().size() > 0) {
                    List<EmpProfessionalDetails> existingProDetail = existingEmployee.getEmpProfessionalDetails();
                    existingProDetail.add(employeeDetails.getEmpProfessionalDetails().get(0));
                    employeeDetails.setEmpProfessionalDetails(employeeDetails.getEmpProfessionalDetails());
                    employeeDetailRepository.save(employeeDetails);
                }

            }
            else {
                employeeDetailRepository.save(employeeDetails);
            }
        }

        else {
            final String finalId = genericModuleRestClientService.generateId(employeeDetails.getClass().getSimpleName());
            final String empAddId=genericModuleRestClientService.generateId(EmpAddress.class.getSimpleName());
            if (finalId != null) {
                employeeDetails.setId(finalId);
                employeeDetailRepository.save(employeeDetails);
            }
        }
        return employeeDetails;
    }
    @Override
    public List<EmployeeDetails> getEmpDetail() {
        Query query = new Query(Criteria.where("deleted").is(false));
        List<EmployeeDetails> employeeDetails = mongoTemplate.find(query, EmployeeDetails.class);
        return employeeDetails;
    }
    @Override
    public EmployeeDetails getEmpDetail(String id) {
        Optional<EmployeeDetails> findById = employeeDetailRepository.findById(id);

        if (findById.isPresent()) {
            EmployeeDetails employeeDetails = findById.get();
            if (employeeDetails.getDeleted()==false)
                return employeeDetails;
        }
        return null;
    }
    @Override
    public List<EmployeeDetails> getEmpDetailEmpId(String employeeId) {
//        Optional<EmployeeDetails> findById = employeeDetailRepository.findById(employeeId);
//
//        if (findById.isPresent()) {
//            EmployeeDetails employeeDetails = findById.get();
//            if (employeeDetails.getDeleted()==false)
//                return employeeDetails;
//        }
//        return null;
        Criteria criteria1=Criteria.where("employeeId").regex(employeeId);
        Criteria criteria2 = Criteria.where("deleted").is(false);
        Criteria criteria = new Criteria().andOperator(criteria1,criteria2);
        Query query = new Query(criteria);
        return mongoOperations.find(query, EmployeeDetails.class);
    }

    @Override
    public String getCurrentDate() {
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        Date date = new Date();
        return formatter.format(date);
    }
    @Override
    public void updateEmpDetail(EmployeeDetails employeeDetails){
        Query query=new Query(Criteria.where("id").is(employeeDetails.getId()));
        EmployeeDetails employeeDetails1=mongoOperations.findOne(query,EmployeeDetails.class);
        if(employeeDetails1!=null)
        {
            employeeDetailRepository.save(employeeDetails);
        }

    }
    @Override
    public void deleteEmpDetail(EmployeeDetails employeeDetails)
    {
        Query query=new Query(Criteria.where("id").is(employeeDetails.getId()));
        EmployeeDetails employeeDetails1=mongoOperations.findOne(query,EmployeeDetails.class);
        if(employeeDetails1!=null) {
            employeeDetails1.setDeleted(true);
            employeeDetailRepository.save(employeeDetails1);
        }
    }

}