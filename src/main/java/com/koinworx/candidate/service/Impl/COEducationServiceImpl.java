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
  
    //if there is no education provided with candidate details, return null
    if(educations == null) return null;
  
    final COEducation lastEducation = educations.get(educations.size()-1); //last in provided list of education
    final String id = lastEducation.getId(); //getting id of last education in list
  
    addCertificates(lastEducation, eduFileList);
  
    Query query = new Query(Criteria.where("id").is(id));
    COEducation education = mongoOperations.findOne(query, COEducation.class);
  
    if(education != null)
      lastEducation.getCertificates().addAll(education.getCertificates());
    else
      education = new COEducation();
  
    BeanUtils.copyProperties(lastEducation, education, COEducation.class);  //copy all properties, from->to
    coEduRepo.save(education);
  
    //add the created/updated education to the provided candidate's property "eduList".
    ArrayList<COEducation> list = new ArrayList<>();
    list.add(education);
    co.setEduList(list);
    return co;
  
  }
  
  private void addCertificates(COEducation education, ArrayList<MultipartFile> eduFileList )throws IOException{
    ArrayList<String> fileIdList = education.getCertificates();
    if(fileIdList==null) fileIdList = new ArrayList<>();
    
    //upload file and store ids of files in fileIdList
    for(MultipartFile file : eduFileList){
      String fId = fileService.addFile(file);
      fileIdList.add(fId);
    }
    education.setCertificates(fileIdList);
    
  }
  
}
