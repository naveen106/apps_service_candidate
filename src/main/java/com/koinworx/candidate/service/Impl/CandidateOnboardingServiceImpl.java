package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;
import com.koinworx.candidate.repository.CandidateOnboardingRepository;
import com.koinworx.candidate.service.CandidateOnboardingService;
import com.koinworx.candidate.service.FileService;
import com.koinworx.candidate.service.Id_GeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CandidateOnboardingServiceImpl implements CandidateOnboardingService {
  
  @Autowired
  Id_GeneratorService id_generatorService;
  
  @Autowired
  CandidateOnboardingRepository coRepo;
  @Autowired
  MongoTemplate mongoTemplate;
  @Autowired
  FileService fileService;
    @Autowired
    MongoOperations mongoOperations;
  
  @Override
  public List<CandidateOnboarding> getAll() {
    return coRepo.findByDeletedFalse();
  }
  
  @Override
  public CandidateOnboarding getById(String id){
    return coRepo.findByIdAndDeletedFalse(id);
  }
  @Override
  public CandidateOnboarding getByCandidateId(String id) {
    return coRepo.findByCandidateIdAndDeletedFalse(id);
  }
  
  @Override
  public Map<String, Object> getDocByCandidateId(@PathVariable("candidateId") String candidateId) {
      Query query = new Query();
      query.addCriteria(Criteria.where("candidateId").is(candidateId));
      query.fields().include("documents").include("expCertificates").include("eduCertificates");
      CandidateOnboarding candidateOnboarding = mongoOperations.findOne(query, CandidateOnboarding.class);
      if(candidateOnboarding == null) {
          return null;
      }
      Map<String, Object> onboardingDetails = new HashMap<>();
      onboardingDetails.put("documents", candidateOnboarding.getDocuments());
      onboardingDetails.put("expCertificates", candidateOnboarding.getExpCertificates());
      onboardingDetails.put("eduCertificates", candidateOnboarding.getEduCertificates());
      return onboardingDetails;
  }
  
  @Override
  public CandidateOnboarding save(CandidateOnboarding co, boolean submit) {
    CandidateOnboarding co2 = coRepo.findByIdAndDeletedFalse(co.getId());
    
    //if there is no document in db, set new id.
    
//    if(co2 == null)
//      setId(co);
//
//    if(submit)
//      co.setSubmitted(true);
//
//    coRepo.save(co);
//    return co;
    
    if(co2 == null && setId(co)){
        if(submit)
          co.setSubmitted(true);
        coRepo.save(co);
        return co;
    }
    return null;
    
  }
  
  
  private boolean setId(CandidateOnboarding co){
//    final long idsuffix = getCandidateOnboardingSequenceNo();
//    final String id = Constants.candidateOnboardingSeqName + idsuffix;
    //co.setId(id);
    final String fieldName = co.getClass().getSimpleName();
    ID_Generator id_generator = id_generatorService.findByFieldName(fieldName);
    
    if(id_generator==null)
      return false;
    
    final String finalId = id_generator.getIdPrefix() + id_generatorService.getCurrentNumber(co);
    co.setId(finalId);
    return true;
  }
  
  private long getCandidateOnboardingSequenceNo() {
  
    final long increaseBy = 1;
  
    Query query = new Query(Criteria.where("candidateOnboardingSeqName").is(Constants.candidateOnboardingSeqName));
    Update update = new Update().inc("candidateOnboardingSeqNum", increaseBy);
  
    FindAndModifyOptions options  = new FindAndModifyOptions();
    options.returnNew(true);
    options.upsert(true);
  
    SequenceGenerator count = mongoTemplate.findAndModify(query, update, options, SequenceGenerator.class);
    return count != null ? count.getCandidateOnboardingSeqNum() : increaseBy;
  }
  
  public boolean alreadyExists(CandidateOnboarding co){
    Query query = new Query(Criteria.where("id").is(co.getId()));
    CandidateOnboarding temp = mongoTemplate.findOne(query, CandidateOnboarding.class);
    return temp != null && temp.getSubmitted();
  }
  
  public void addDocuments(CandidateOnboarding co, ArrayList<MultipartFile> docs)throws IOException {
    if(docs == null)return;
    ArrayList<LoadFile> documents = new ArrayList<>();
    docs.parallelStream().forEach(file->{
      try{
        LoadFile loadFile = new LoadFile();
        loadFile.setFileId(fileService.addFile(file));
        loadFile.setFilename(file.getOriginalFilename());
        loadFile.setFileType(file.getContentType());
        loadFile.setDocumentType("Other"); //we should not use hard coded value, but just using it for now.
        documents.add(loadFile);
      }catch(IOException e){
        throw new RuntimeException("could not add the file",e);
      }
    });
    co.setDocuments(documents);
  }
  
  
}
