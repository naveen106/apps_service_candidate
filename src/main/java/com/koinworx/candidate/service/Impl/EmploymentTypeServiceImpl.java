package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.EmploymentType;
import com.koinworx.candidate.repository.EmploymentTypeRepository;
import com.koinworx.candidate.service.EmploymentTypeService;
import com.koinworx.candidate.service.GenericModuleRestClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class EmploymentTypeServiceImpl implements EmploymentTypeService {

    @Autowired
    MongoTemplate mongoTemplate;
    @Autowired
    EmploymentTypeRepository employmentTypeRepository;

    @Autowired
    GenericModuleRestClient genericModuleRestClient;

    @Override
    public EmploymentType addEmploymentType(EmploymentType employmentType){
        if(employmentType == null)return null;
        final String id = genericModuleRestClient.generateId(employmentType.getClass().getSimpleName());
        if(id!=null) {
            employmentType.setId(id);
            return employmentTypeRepository.insert(employmentType);
        }
        return null;
    }

    @Override
    public void deleteEmploymentType(String id){
        Criteria criteria1 = Criteria.where(EmploymentType.Fields.id).is(id);
        Criteria criteria2 = Criteria.where(EmploymentType.Fields.deleted).is(false);
        Criteria criteria = new Criteria().andOperator(criteria1,criteria2);

        Query query = new Query(criteria);

        Update update = new Update().set(EmploymentType.Fields.deleted,true);
        mongoTemplate.findAndModify(query,update,EmploymentType.class);

    }
    @Override
    public EmploymentType updateEmploymentType(EmploymentType employmentType){
        if(employmentType==null)return null;
        if(employmentTypeRepository.findByIdAndDeletedFalse(employmentType.getId()) != null)
            return mongoTemplate.save(employmentType);
        return null;
    }
}
