package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.ID_Generator;
import com.koinworx.candidate.repository.ID_GeneratorRepository;
import com.koinworx.candidate.service.Id_GeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class ID_GeneratorServiceImpl implements Id_GeneratorService {
 
  @Autowired
  ID_GeneratorRepository id_generatorRepository;
  @Autowired
  MongoTemplate mongoTemplate;
  
  @Override
  public ID_Generator addIdGenerator(ID_Generator id_generator){
    //to avoid duplicacy, I will give only those id_generator objects who are not in databasee already,
    // using Hashset (after getting all class name from different modules)
    if(id_generator==null)return null;
//    Query query = new Query(Criteria.where(ID_Generator.Fields.fieldName).is(id_generator.getFieldName()));
//    long count = mongoTemplate.count(query,ID_Generator.class);
//    if(count == 0){
//      id_generator.setId(id_generator.getIdPrefix()+(id_generator.getCurrentNum()+1));
//      return id_generatorRepository.insert(id_generator);
//    }
    final String fieldName = id_generator.getClass().getSimpleName();
    ID_Generator id_generator1 = findByFieldName(fieldName);

    if(id_generator1==null)
      return null;

    final String finalId = id_generator1.getIdPrefix()+getCurrentNumber(id_generator);
    id_generator.setId(finalId);
    return id_generatorRepository.insert(id_generator);
  }
  
  @Override
  public ID_Generator updateIdGenerator(ID_Generator id_generator){
    if(id_generator==null) return null;
    boolean exists = id_generatorRepository.existsByIdAndDeletedFalse(id_generator.getId());
    return exists ? id_generatorRepository.save(id_generator) : null;
  }
  
  @Override
  public void deleteIdGenerator(String id){
    Query query = new Query(Criteria.where(ID_Generator.Fields.id).is(id));
    Update update = new Update().set(ID_Generator.Fields.deleted,true);
    mongoTemplate.findAndModify(query,update,ID_Generator.class);
  }
  
  @Override
  public ID_Generator findByFieldName(String fieldName){
      return id_generatorRepository.findByFieldNameAndDeletedFalse(fieldName);
  }
  
  @Override
  public <T> Long getCurrentNumber(T generic) {
    
    final long increaseBy = 1;
    Criteria criteria1 = Criteria.where(ID_Generator.Fields.fieldName).is(generic.getClass().getSimpleName());
    Criteria criteria2 = Criteria.where(ID_Generator.Fields.deleted).is(false);
    Criteria criteria = new Criteria().andOperator(criteria1, criteria2);
    
    Query query = new Query(criteria);
    
    Update update = new Update().inc(ID_Generator.Fields.currentNum,increaseBy);
    FindAndModifyOptions options = new FindAndModifyOptions();
    options.upsert(true);
    options.returnNew(true);
    ID_Generator id_generator = mongoTemplate.findAndModify(query,update,options, ID_Generator.class);
    return id_generator != null ? id_generator.getCurrentNum() : null;
  }
  
  
}
