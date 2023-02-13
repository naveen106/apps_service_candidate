package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.EmploymentStatus;
import com.koinworx.candidate.repository.EmploymentStatusRepository;
import com.koinworx.candidate.repository.EmploymentTypeRepository;
import com.koinworx.candidate.service.EmploymentStatusService;
import com.koinworx.candidate.service.Id_GeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;


@Service
public class EmploymentStatusServiceImpl implements EmploymentStatusService {
    @Autowired
    MongoTemplate mongoTemplate;
    @Autowired
    EmploymentStatusRepository employmentStatusRepository;

    @Autowired
    Id_GeneratorService id_generatorService;

    @Override
    public EmploymentStatus addEmploymentStatus(EmploymentStatus employmentStatus){
        if(employmentStatus == null)return null;
        final String id = id_generatorService.generateId(employmentStatus.getClass().getSimpleName());
        if(id!=null) {
            employmentStatus.setId(id);
            return employmentStatusRepository.insert(employmentStatus);
        }
        return null;
    }
    @Override
    public void deleteEmploymentStatus(String id){
        Criteria criteria1 = Criteria.where(EmploymentStatus.Fields.id).is(id);
        Criteria criteria2 = Criteria.where(EmploymentStatus.Fields.deleted).is(false);
        Criteria criteria = new Criteria().andOperator(criteria1,criteria2);

        Query query = new Query(criteria);

        Update update = new Update().set(EmploymentStatus.Fields.deleted,true);
        mongoTemplate.findAndModify(query,update,EmploymentStatus.class);

    }

    @Override
    public EmploymentStatus updateEmploymentStatus(EmploymentStatus employmentStatus){
        if(employmentStatus==null)return null;
        if(employmentStatusRepository.findByIdAndDeletedFalse(employmentStatus.getId()) != null)
            return mongoTemplate.save(employmentStatus);
        return null;
    }


}
