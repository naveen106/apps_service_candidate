package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.COExperience;
import com.koinworx.candidate.model.CandidateOnboarding;
import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.SequenceGenerator;
import com.koinworx.candidate.repository.COExperienceRepository;
import com.koinworx.candidate.service.COExperienceService;
import com.koinworx.candidate.service.FileService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

@Service
public class COExperienceServiceImpl implements COExperienceService {
  @Autowired
  COExperienceRepository coExpRepo;
  @Autowired
  MongoOperations mongoOperations;
  @Autowired
  FileService fileService;
  @Override
  public void saveExperience(CandidateOnboarding co, ArrayList<MultipartFile> expFileList) throws IOException {
    
    ArrayList<COExperience> experiences = co.getExpList();
    //if there is no experience provided with candidate details, return same object
    if(experiences == null) return;
    
    addExpCertificates(co, expFileList);
    
    
    //save all experiences in db
    for(COExperience exp : experiences){
      
      final String id = exp.getId();
      Query query = new Query(Criteria.where("id").is(id));
      COExperience experience = mongoOperations.findOne(query, COExperience.class);
      
      if(experience == null)
        setId(exp);
      coExpRepo.save(exp);
    }
    
    co.setExpList(experiences); //set saved experiences
    
  }
  private void addExpCertificates(CandidateOnboarding co, ArrayList<MultipartFile> expFileList )throws IOException{
    
    if(expFileList == null)return;
    
    ArrayList<String> fileIdList = new ArrayList<>();
    
    //upload file and store ids of files in fileIdList
    for(MultipartFile file : expFileList){
      String fId = fileService.addFile(file);
      fileIdList.add(fId);
    }
    co.setExpCertificates(fileIdList);
  }
  
  private void setId(COExperience coExp){
    final long idSuffix = getCOExpSequenceNo();
    final String id = Constants.COExpSeqName + idSuffix;
    coExp.setId(id);
  }
  
  public long getCOExpSequenceNo() {
    
    final long increaseBy = 1;
    
    Query query = new Query(Criteria.where("COExpSeqName").is(Constants.COExpSeqName));
    Update update = new Update().inc(SequenceGenerator.Fields.COExpSeqNum, increaseBy);
    
    FindAndModifyOptions options  = new FindAndModifyOptions();
    options.returnNew(true);
    options.upsert(true);
    
    SequenceGenerator count = mongoOperations.findAndModify(query, update, options, SequenceGenerator.class);
    
    return count!=null? count.getCOExpSeqNum() : increaseBy;
    
  }
}
