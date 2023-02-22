package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.EmpEmergencyContact;
import com.koinworx.candidate.repository.EmpEmgContRepository;
import com.koinworx.candidate.service.EmpEmgContService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class EmpEmgContServiceImpl implements EmpEmgContService {

    @Autowired
    EmpEmgContRepository empEmgContRepository;
    @Autowired
    private GenericModuleRestClientServiceImpl genericModuleRestClientService;
    @Autowired
    MongoOperations mongoOperations;

    @Override
    public EmpEmergencyContact saveEmpEmgCont(EmpEmergencyContact empEmergencyContact) {
        final String finalId = genericModuleRestClientService.generateId(empEmergencyContact.getClass().getSimpleName());
        if (finalId != null) {
            empEmergencyContact.setId(finalId);
            empEmgContRepository.save(empEmergencyContact);
        }
        return null;
    }

    @Override
    public List<EmpEmergencyContact> getEmpEmgCont() {
        Query query = new Query(Criteria.where("deleted").is(false));
        List<EmpEmergencyContact> empEmergencyContacts = mongoOperations.find(query, EmpEmergencyContact.class);
        return empEmergencyContacts;
    }

    @Override
    public EmpEmergencyContact getEmpEmgCont(String id) {
        Optional<EmpEmergencyContact> findById = empEmgContRepository.findById(id);

        if (findById.isPresent()) {
            EmpEmergencyContact emergencyContact = findById.get();
            if (emergencyContact.getDeleted()==false)
                return emergencyContact;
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
    public void updateEmpEmgCont(EmpEmergencyContact empEmergencyContact){
        Query query=new Query(Criteria.where("id").is(empEmergencyContact.getId()));
        EmpEmergencyContact emergencyContact=mongoOperations.findOne(query,EmpEmergencyContact.class);
        if(emergencyContact!=null)
        {
            empEmgContRepository.save(empEmergencyContact);
        }

    }
    @Override
    public void deleteEmpEmgCont(EmpEmergencyContact emergencyContact)
    {
        Query query=new Query(Criteria.where("id").is(emergencyContact.getId()));
        EmpEmergencyContact emergencyContact1=mongoOperations.findOne(query,EmpEmergencyContact.class);
        if(emergencyContact1!=null) {
            emergencyContact1.setDeleted(true);
            empEmgContRepository.save(emergencyContact1);
        }
    }
}
