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
  
    //if there is no experience provided with candidate details, return null
    if(experiences == null) return null;
  
    final COExperience lastExperience = experiences.get(experiences.size()-1); //last in provided list of experience
    final String id = lastExperience.getId(); //getting id of last experience in list
    
    addCertificates(lastExperience, expFileList);
    
    Query query = new Query(Criteria.where("id").is(id));
    COExperience experience = mongoOperations.findOne(query, COExperience.class);
    
    if(experience != null)
      lastExperience.getCertificates().addAll(experience.getCertificates());
    else
      experience = new COExperience();
    
    BeanUtils.copyProperties(lastExperience, experience, COExperience.class);  //copy all properties, from->to
    
    coExpRepo.save(experience);
    
    //add the created/updated experience to the provided candidate's property "expList".
    ArrayList<COExperience> list = new ArrayList<>();
    list.add(experience);
    co.setExpList(list);
    return co;
    
  }
  
  private void addCertificates(COExperience experience, ArrayList<MultipartFile> expFileList )throws IOException{
   
    ArrayList<String> fileIdList = experience.getCertificates();
    if(fileIdList==null) fileIdList = new ArrayList<>();
  
    //upload file and store ids of files in fileIdList
    for(MultipartFile file : expFileList){
      String fId = fileService.addFile(file);
      fileIdList.add(fId);
    }
    
    
    experience.setCertificates(fileIdList);
    
  }
}
