package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Designation;
import com.koinworx.candidate.repository.DesignationRepository;
import com.koinworx.candidate.service.DesignationService;
import com.koinworx.candidate.service.GenericModuleRestClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class DesignationServiceImpl implements DesignationService {
    @Autowired
    MongoTemplate mongoTemplate;
    @Autowired
    DesignationRepository designationRepository;
    @Autowired
    GenericModuleRestClient genericModuleRestClient;

    @Override
    public Designation addDesignation(Designation designation) {
        if (designation == null)
            return null;
        final String id = genericModuleRestClient.generateId(designation.getClass().getSimpleName());
        if (id != null) {
            designation.setId(id);
            return designationRepository.insert(designation);
        }

        return null;
    }
    @Override
    public void deleteDesignation(String id){
        Criteria criteria1 = Criteria.where(Designation.Fields.id).is(id);
        Criteria criteria2 = Criteria.where(Designation.Fields.deleted).is(false);
        Criteria criteria = new Criteria().andOperator(criteria1,criteria2);

        Query query = new Query(criteria);

        Update update = new Update().set(Designation.Fields.deleted,true);
        mongoTemplate.findAndModify(query,update,Designation.class);

    }

    @Override
    public Designation updateDesignation(Designation designation){
        if(designation==null)return null;
        if(designationRepository.findByIdAndDeletedFalse(designation.getId()) != null)
            return mongoTemplate.save(designation);
        return null;
    }

}
