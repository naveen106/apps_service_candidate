package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.config.Constants;
import com.koinworx.candidate.helper.LoadFile;
import com.koinworx.candidate.helper.SuccessResponse;
import com.koinworx.candidate.model.*;
import com.koinworx.candidate.repository.CandidateOnboardingRepository;
import com.koinworx.candidate.service.CandidateOnboardingService;
import com.koinworx.candidate.service.FileService;
import com.koinworx.candidate.service.GenericModuleRestClient;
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
  GenericModuleRestClient genericModuleRestClient;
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
  public SuccessResponse save(CandidateOnboarding co, boolean submit) {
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
    
    SuccessResponse<CandidateOnboarding> successResponse = new SuccessResponse<>();
    
    if(co2!=null ){
      
      if(co2.getSubmitted()){
        successResponse.setResponseMessage("Form already submitted.");
        return successResponse;
      }
      
      if(submit)  //if request is for submit
        co.setSubmitted(true); //set submitted to true.
      
      successResponse.setResponseValue(coRepo.save(co));
      successResponse.setResponseMessage("Form saved.");
      return successResponse;
    }
    
    //setId(co);
    successResponse.setResponseValue(coRepo.save(co));
    successResponse.setResponseMessage("Form saved.");
    return successResponse;
    
//
//    if(co.getId()==null && setId(co)){
//        if(submit)
//          co.setSubmitted(true);
//        coRepo.save(co);
//        return co;
//    }
//    else {
//      if(!co2.getSubmitted())
//        co.s
//      coRepo.save(co);
//    }
//
  
  }

  
  private boolean setId(CandidateOnboarding co){
//    final long idsuffix = getCandidateOnboardingSequenceNo();
//    final String id = Constants.candidateOnboardingSeqName + idsuffix;
    //co.setId(id);
    
    final String finalId = genericModuleRestClient.generateId(co.getClass().getSimpleName());
    if (finalId!=null) {
      co.setId(finalId);
      return true;
    }
    return false;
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
    CandidateOnboarding candidateOnboarding = coRepo.findByIdAndDeletedFalse(co.getId());
    return candidateOnboarding != null && candidateOnboarding.getSubmitted();
  }
  
  @Override
  public void addDocumentsAndIdentities(CandidateOnboarding co, ArrayList<MultipartFile> docs, ArrayList<MultipartFile> identityFileList)throws IOException {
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
  
    ArrayList<LoadFile> identities = new ArrayList<>();
    identityFileList.parallelStream().forEach(file->{
      try{
        LoadFile loadFile = new LoadFile();
        loadFile.setFileId(fileService.addFile(file));
        loadFile.setFilename(file.getOriginalFilename());
        loadFile.setFileType(file.getContentType());
        loadFile.setDocumentType("Identity"); //we should not use hard coded value, but just using it for now.
        identities.add(loadFile);
      }catch(IOException e){
        throw new RuntimeException("\ncould not add the file.\n",e);
      }
    });
    co.setIdentityProofs(identities);
  }
  
  
}
