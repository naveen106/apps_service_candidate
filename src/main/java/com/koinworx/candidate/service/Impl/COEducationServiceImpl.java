package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;

import com.koinworx.candidate.repository.COEducationRepository;
import com.koinworx.candidate.service.COEducationService;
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

@Service
public class COEducationServiceImpl implements COEducationService {
  @Autowired
  COEducationRepository coEduRepo;
  @Autowired
  MongoOperations mongoOperations;
  
  @Autowired
  FileService fileService;
  
  
  @Override
  public void saveEducation(CandidateOnboarding co, ArrayList<MultipartFile> eduFileList) throws IOException {
  
    ArrayList<COEducation> educations = co.getEduList();
    //if there is no education provided with candidate details, return same object;
    if(educations == null) return;
    
    addEduCertificates(co, eduFileList);
  
    //save all educations in db
    for(COEducation edu : educations){
    
      final String id = edu.getId();
      Query query = new Query(Criteria.where("id").is(id));
      COEducation education = mongoOperations.findOne(query, COEducation.class);
    
      if(education == null)
        setId(edu);
      coEduRepo.save(edu);
    }
  
    co.setEduList(educations); //set saved educations
    
  }
  
  private void addEduCertificates(CandidateOnboarding co, ArrayList<MultipartFile> eduFileList )throws IOException{
    if(eduFileList == null)return;
    ArrayList<String> fileIdList = new ArrayList<>();
    //upload file and store ids of files in fileIdList
    for(MultipartFile file : eduFileList){
      String fId = fileService.addFile(file);
      fileIdList.add(fId);
    }
    co.setEduCertificates(fileIdList);
  }
  
  private void setId(COEducation coEdu){
    final long idSuffix = getCOEduSeqNum();
    final String id = Constants.COEduSeqName + idSuffix;
    coEdu.setId(id);
  }
  
  public long getCOEduSeqNum() {
    
    final long increaseBy = 1;
    
    Query query = new Query(Criteria.where("COEduSeqName").is(Constants.COEduSeqName));
    Update update = new Update().inc(SequenceGenerator.Fields.COEduSeqNum, increaseBy);
    
    FindAndModifyOptions options  = new FindAndModifyOptions();
    options.returnNew(true);
    options.upsert(true);
    
    SequenceGenerator count = mongoOperations.findAndModify(query, update, options, SequenceGenerator.class);
    
    return count!=null? count.getCOEduSeqNum() : increaseBy;
    
  }
}
