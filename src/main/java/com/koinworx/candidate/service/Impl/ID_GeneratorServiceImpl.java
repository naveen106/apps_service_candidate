package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.ID_Generator;
import com.koinworx.candidate.repository.ID_GeneratorRepository;
import com.koinworx.candidate.service.GenericModuleRestClient;
import com.koinworx.candidate.service.Id_GeneratorService;
import com.koinworx.candidate.service.RequirementModuleRestClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AssignableTypeFilter;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Service
public class ID_GeneratorServiceImpl implements Id_GeneratorService {
 
  @Autowired
  ID_GeneratorRepository id_generatorRepository;
  @Autowired
  MongoTemplate mongoTemplate;
  
  @Autowired
  GenericModuleRestClient genericModuleRestClientService;
  
  @Autowired
  RequirementModuleRestClientService requirementModuleRestClientService;
  private final String ID_GEN_ClassName = ID_Generator.class.getSimpleName();
  
  @Override
  public Set<String> getAllFieldNames(){
    Set<String> modelClassesOfCandidate = getFieldNamesForCandidateModule();
    List<String> modelClassesOfGeneric = genericModuleRestClientService.getModelPackageClassesList();
    List<String> modelClassesOfRequirement = requirementModuleRestClientService.getModelPackageClassesList();
  
    Set<String> allClassesCombined = new HashSet<>(modelClassesOfCandidate);
//
//    System.out.println("\n\n=======================================================================================================================================\n\n");
//    System.out.println("\n\n"+"generic "+modelClassesOfGeneric+"\n\n");
//    System.out.println("\n\n"+"candidate "+modelClassesOfCandidate+"\n\n");
//    System.out.println("\n\n"+"requirement "+modelClassesOfRequirement+"\n\n");
//
    allClassesCombined.addAll(modelClassesOfGeneric);
    allClassesCombined.addAll(modelClassesOfRequirement);
    
    Query query = new Query();
    query.fields().include(ID_Generator.Fields.fieldName);
    
    List<ID_Generator> list = mongoTemplate.find(query,ID_Generator.class);
    list.parallelStream().forEach(id_generator -> allClassesCombined.remove(id_generator.getFieldName()));
    
    return allClassesCombined;
  }
  
  @Override
  public ID_Generator addIdGenerator(ID_Generator id_generator){
    //to avoid duplicacy, I will give only those id_generator objects who are not in databasee already,
    // using Hashset (after getting all class name from different modules)
    if(id_generator==null) return null;
    
 
    ID_Generator id_generator1 = id_generatorRepository.findByFieldNameAndDeletedFalse(ID_GEN_ClassName);
    
    if(id_generator1==null){
      if(id_generator.getFieldName().equals(ID_GEN_ClassName)) //if what they are adding is for ID_Generator itself
        return setAndSaveDefaultValues(id_generator);
      else
        id_generator1 = setAndSaveDefaultValues(); //otherwise set default values for this before adding any new document.
    }
  
    //set the document ID
    id_generator.setId(id_generator1.getIdPrefix()+(id_generator1.getCurrentNum()+1));
    
    //increase the count(currentNum) because a new ID_Generator document is being added.
    increaseCurrentNum();
    
    //return the added document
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
  
  private HashSet<String> getFieldNamesForCandidateModule(){
    ClassPathScanningCandidateComponentProvider provider = new ClassPathScanningCandidateComponentProvider(false);
    provider.addIncludeFilter(new AssignableTypeFilter(Object.class));
  
    Set<BeanDefinition> components = provider.findCandidateComponents(Constants.modelPackageFullyQualifiedName);
    HashSet<String> classNames = new HashSet<>();
  
    for(BeanDefinition component : components) {
      String fullyQualifiedClassName = component.getBeanClassName();
      String className = Objects.requireNonNull(fullyQualifiedClassName).substring(fullyQualifiedClassName.lastIndexOf(".") + 1);
      //dollar sign in class name represents that there is an inner class on the right side of $ sign.
      if(!className.contains("$"))
        classNames.add(className);
    }
    return classNames;
  }
  private ID_Generator setAndSaveDefaultValues(){
    ID_Generator id_generator = new ID_Generator();
    id_generator.setId(Constants.defaultIDGeneratorIdPrefix + 1);
    id_generator.setFieldName(id_generator.getClass().getSimpleName());
    id_generator.setCurrentNum(1L);
    id_generator.setIdPrefix(Constants.defaultIDGeneratorIdPrefix);
    id_generator.setDescription("for ID_Generator");
    return mongoTemplate.insert(id_generator);
  }
  
  private ID_Generator setAndSaveDefaultValues(ID_Generator id_generator){
    final String fieldName = id_generator.getFieldName();
    
    id_generator.setId(id_generator.getIdPrefix()+id_generator.getCurrentNum()+1);
    id_generator.setCurrentNum(id_generator.getCurrentNum()+1);
    return id_generatorRepository.insert(id_generator);
  }
  
  private void increaseCurrentNum(){
    Criteria criteria1 = Criteria.where(ID_Generator.Fields.deleted).is(false);
    Criteria criteria2 = Criteria.where(ID_Generator.Fields.fieldName).is(ID_GEN_ClassName);
    Criteria criteria  = new Criteria().andOperator(criteria1,criteria2);
    Query query = new Query(criteria);
    Update update = new Update().inc(ID_Generator.Fields.currentNum,1);
    FindAndModifyOptions options = new FindAndModifyOptions().upsert(true).returnNew(true);
    mongoTemplate.findAndModify(query,update,options,ID_Generator.class);
  }
  
}
