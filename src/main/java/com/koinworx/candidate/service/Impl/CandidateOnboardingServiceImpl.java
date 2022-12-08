package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;
import com.koinworx.candidate.repository.CandidateOnboardingRepository;
import com.koinworx.candidate.service.CandidateOnboardingService;
import com.koinworx.candidate.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.*;

@Service
public class CandidateOnboardingServiceImpl implements CandidateOnboardingService {
  
  @Autowired
  CandidateOnboardingRepository coRepo;
  @Autowired
  MongoOperations mongoOperations;
  @Autowired
  FileService fileService;
  
  @Override
  public CandidateOnboarding save(CandidateOnboarding co, boolean submit) {
    
    Query query = new Query(Criteria.where("referenceId").is(co.getReferenceId()));
    CandidateOnboarding co2 = mongoOperations.findOne(query, CandidateOnboarding.class);
    
    //if there is no document in db, set new id.
    if(co2 == null)
      setId(co);

    if(submit)
      co.setSubmitted(true);
    
    coRepo.save(co);
    return co;
  }
  
  
  private void setId(CandidateOnboarding co){
    final long idsuffix = getOnboardingCandidateSequenceNo();
    final String id = Constants.candidateOnboardingSeqName + idsuffix;
    co.setReferenceId(id);
  }
  
  private long getOnboardingCandidateSequenceNo() {
  
    final long increaseBy = 1;
  
    Query query = new Query(Criteria.where("candidateOnboardingSeqName").is(Constants.candidateOnboardingSeqName));
    Update update = new Update().inc("candidateOnboardingSeqNum", increaseBy);
  
    FindAndModifyOptions options  = new FindAndModifyOptions();
    options.returnNew(true);
    options.upsert(true);
  
    SequenceGenerator count = mongoOperations.findAndModify(query, update, options, SequenceGenerator.class);
    return count != null ? count.getCandidateOnboardingSeqNum() : increaseBy;
  }
  
  public boolean alreadyExists(CandidateOnboarding co){
    Query query = new Query(Criteria.where("referenceId").is(co.getReferenceId()));
    CandidateOnboarding temp = mongoOperations.findOne(query, CandidateOnboarding.class);
    return temp != null && temp.getSubmitted();
  }
  
  public void addDocuments(CandidateOnboarding co, ArrayList<MultipartFile> docs)throws IOException {
    
    if(docs == null)return;
  
    ArrayList<String> fileIdList = new ArrayList<>();
  
    //upload file and store ids of files in fileIdList
    for(MultipartFile file : docs){
      String fId = fileService.addFile(file);
      fileIdList.add(fId);
    }
    co.setDocuments(fileIdList);
  }
  
  
}
