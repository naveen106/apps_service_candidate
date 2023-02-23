package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.EmpProfessionalDetails;
import com.koinworx.candidate.repository.EmpProfessionalRepository;
import com.koinworx.candidate.service.EmpProfDetailService;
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
public class EmpProfDetailsServiceImpl implements EmpProfDetailService {

    @Autowired
    MongoOperations mongoOperations;
    @Autowired
    MongoTemplate mongoTemplate;
    @Autowired
    EmpProfessionalRepository empProfessionalRepository;
    @Autowired
    GenericModuleRestClient genericModuleRestClient;

    @Override
    public EmpProfessionalDetails saveEmpProDetail(EmpProfessionalDetails empProfessionalDetails) {
        final String finalId = genericModuleRestClient.generateId(empProfessionalDetails.getClass().getSimpleName());
        if (finalId != null) {
            empProfessionalDetails.setId(finalId);
            empProfessionalRepository.save(empProfessionalDetails);
        }
        return null;
    }

    @Override
    public List<EmpProfessionalDetails> getEmpProDetail() {
        Query query = new Query(Criteria.where("deleted").is(false));
        List<EmpProfessionalDetails> empProfessionalDetailsList = mongoTemplate.find(query, EmpProfessionalDetails.class);
        return empProfessionalDetailsList;
    }

    @Override
    public EmpProfessionalDetails getEmpProDetail(String id) {
        Optional<EmpProfessionalDetails> findById = empProfessionalRepository.findById(id);

        if (findById.isPresent()) {
            EmpProfessionalDetails empProfessionalDetails = findById.get();
            if (empProfessionalDetails.getDeleted()==false)
                return empProfessionalDetails;
        }
        return null;
    }

    @Override
    public String getCurrentDate() {
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        Date date = new Date();
        return formatter.format(date);
    }
    @Override
    public void updateEmpProDetail(EmpProfessionalDetails empProfessionalDetails){
        Query query=new Query(Criteria.where("id").is(empProfessionalDetails.getId()));
        EmpProfessionalDetails empProfessionalDetails1=mongoOperations.findOne(query,EmpProfessionalDetails.class);
        if(empProfessionalDetails1!=null)
        {
            empProfessionalRepository.save(empProfessionalDetails);
        }

    }
    @Override
    public void deleteEmpProDetail(EmpProfessionalDetails empProfessionalDetails)
    {
        Query query=new Query(Criteria.where("id").is(empProfessionalDetails.getId()));
        EmpProfessionalDetails empProfessionalDetails1=mongoOperations.findOne(query,EmpProfessionalDetails.class);
        if(empProfessionalDetails1!=null) {
            empProfessionalDetails1.setDeleted(true);
            empProfessionalRepository.save(empProfessionalDetails1);
        }
    }
}