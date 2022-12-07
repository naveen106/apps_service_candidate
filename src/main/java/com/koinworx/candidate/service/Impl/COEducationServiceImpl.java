package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.COEducation;

import com.koinworx.candidate.model.CandidateOnboarding;
import com.koinworx.candidate.repository.COEducationRepository;
import com.koinworx.candidate.service.COEducationService;
import com.koinworx.candidate.service.FileService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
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
  public CandidateOnboarding saveEducation(CandidateOnboarding co, ArrayList<MultipartFile> eduFileList) throws IOException {
  
    ArrayList<COEducation> educations = co.getEduList();
    //if there is no education provided with candidate details, return same object;
    if(educations == null) return co;
    
    addEduCertificates(co, eduFileList);
  
    //save all educations in db
    for(COEducation edu : educations){
      final String id = edu.getId();
      Query query = new Query(Criteria.where("id").is(id));
      COEducation education = mongoOperations.findOne(query, COEducation.class);
      
      if(education == null) education = new COEducation();
      
      BeanUtils.copyProperties(edu, education, COEducation.class);  //copy all properties, from->to
      coEduRepo.save(education);
    }
  
    co.setEduList(educations); //set saved educations
    return co;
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
}
