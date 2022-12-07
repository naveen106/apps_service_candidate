package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.COExperience;
import com.koinworx.candidate.model.CandidateOnboarding;
import com.koinworx.candidate.repository.COExperienceRepository;
import com.koinworx.candidate.service.COExperienceService;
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
public class COExperienceServiceImpl implements COExperienceService {
  @Autowired
  COExperienceRepository coExpRepo;
  @Autowired
  MongoOperations mongoOperations;
  @Autowired
  FileService fileService;
  @Override
  public CandidateOnboarding saveExperience(CandidateOnboarding co, ArrayList<MultipartFile> expFileList) throws IOException {
    
    ArrayList<COExperience> experiences = co.getExpList();
    //if there is no experience provided with candidate details, return same object
    if(experiences == null) return co;
    
    addExpCertificates(co, expFileList);
    
    //save all experiences in db
    for(COExperience exp : experiences){
      
      final String id = exp.getId();
      Query query = new Query(Criteria.where("id").is(id));
      COExperience experience = mongoOperations.findOne(query, COExperience.class);
      
      if (experience == null) experience = new COExperience();
      
      BeanUtils.copyProperties(exp, experience, COExperience.class);  //copy all properties, from->to
      coExpRepo.save(experience);
    }
    
    co.setExpList(experiences); //set saved experiences
    return co;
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
}
