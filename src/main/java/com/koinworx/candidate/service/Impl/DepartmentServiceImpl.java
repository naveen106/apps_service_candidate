package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Department;
import com.koinworx.candidate.repository.DepartmentRepository;
import com.koinworx.candidate.service.DepartmentService;
import com.koinworx.candidate.service.GenericModuleRestClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    MongoTemplate mongoTemplate;
    @Autowired
    DepartmentRepository departmentRepository;
    @Autowired
    GenericModuleRestClient genericModuleRestClient;

    @Override
    public Department addDepartment(Department department) {
        if (department == null)
            return null;
        final String id = genericModuleRestClient.generateId(department.getClass().getSimpleName());
        if (id != null) {
            department.setId(id);
            return departmentRepository.insert(department);
        }
        return null;
    }
    @Override
     public void deleteDepartment(String id)
    {
        Criteria criteria1 = Criteria.where(Department.Fields.id).is(id);
        Criteria criteria2 = Criteria.where(Department.Fields.deleted).is(false);
        Criteria criteria = new Criteria().andOperator(criteria1,criteria2);

        Query query = new Query(criteria);

        Update update = new Update().set(Department.Fields.deleted,true);
        mongoTemplate.findAndModify(query,update,Department.class);
    }
    @Override
    public Department updateDepartment(Department department){
        if(department==null)return null;
        if(departmentRepository.findByIdAndDeletedFalse(department.getId()) != null)
            return mongoTemplate.save(department);
        return null;
    }
}
