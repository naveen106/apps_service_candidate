package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.COEducation;
import com.koinworx.candidate.model.EmpAddress;
import com.koinworx.candidate.model.EmployeeDetails;
import com.koinworx.candidate.repository.EmpAddressRepository;
import com.koinworx.candidate.service.EmpAddressService;
import com.koinworx.candidate.service.GenericModuleRestClient;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class EmpAddressServiceImpl implements EmpAddressService {

    @Autowired
    EmpAddressRepository empAddressRepository;
    @Autowired
    private GenericModuleRestClient genericModuleRestClientService;
    @Autowired
    MongoOperations mongoOperations;

//    @Override
//    public void saveAddress(EmployeeDetails employeeDetails) {
//        List<EmpAddress> empAddresses = employeeDetails.getEmpAddress();
//        empAddresses.stream()
//                .filter(empAdd -> empAdd.getId() == null || !empAddressRepository.findById(empAdd.getId()).isPresent())
//                .forEach(this::setIdAndSave);
//        employeeDetails.setEmpAddress(empAddresses); //set saved educations
//    }
//    private EmpAddress setIdAndSave(EmpAddress empAddress){
//        final String finalId = genericModuleRestClientService.generateId(empAddress.getClass().getSimpleName());
//        if (finalId!=null) {
//            empAddress.setId(finalId);
//            return empAddressRepository.insert(empAddress);
//        }
//        return null;
//    }

    @Override
    public EmpAddress saveEmpAddress(EmpAddress empAddress) {
        final String finalId = genericModuleRestClientService.generateId(empAddress.getClass().getSimpleName());
        if (finalId != null) {
            empAddress.setId(finalId);
            empAddressRepository.save(empAddress);
        }
        return null;
    }

    @Override
    public List<EmpAddress> getEmpAddress() {
        Query query = new Query(Criteria.where("deleted").is(false));
        List<EmpAddress> empAddressList = mongoOperations.find(query, EmpAddress.class);
        return empAddressList;
    }

    @Override
    public EmpAddress getEmpAddress(String id) {
        Optional<EmpAddress> findById = empAddressRepository.findById(id);

        if (findById.isPresent()) {
            EmpAddress empAddressEntity = findById.get();
            if (empAddressEntity.getDeleted()==false)
                return empAddressEntity;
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
    public void updateEmpAddress(EmpAddress empAddress){
        Query query=new Query(Criteria.where("id").is(empAddress.getId()));
        EmpAddress empAddress1=mongoOperations.findOne(query,EmpAddress.class);
        if(empAddress1!=null)
        {
            empAddressRepository.save(empAddress);
        }

    }
    @Override
    public void deleteEmpAddress(EmpAddress empAddress)
    {
        Query query=new Query(Criteria.where("id").is(empAddress.getId()));
        EmpAddress content1=mongoOperations.findOne(query,EmpAddress.class);
        if(content1!=null) {
            content1.setDeleted(true);
            empAddressRepository.save(content1);
        }
    }

}
