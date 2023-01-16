package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;
import com.koinworx.candidate.repository.COEducationRepository;
import com.koinworx.candidate.service.COEducationService;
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
import java.util.ArrayList;
import java.util.Optional;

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
    educations.forEach(coEducation -> {
      Optional<COEducation> education = coEduRepo.findById(coEducation.getId());
      if(!education.isPresent())
        setIdAndSave(coEducation);
    });
    co.setEduList(educations); //set saved educations
  }
  
  private void addEduCertificates(CandidateOnboarding co, ArrayList<MultipartFile> eduFileList )throws IOException{
    if(eduFileList == null) return;
    ArrayList<LoadFile> educationCertificates = new ArrayList<>();
    
    eduFileList.parallelStream().forEach(file -> {
      try {
        LoadFile loadFile = new LoadFile();
        loadFile.setFileId(fileService.addFile(file));
        loadFile.setFilename(file.getOriginalFilename());
        loadFile.setFileType(file.getContentType());
        loadFile.setDocumentType("Education"); //we should not use hard coded value, but just using it for now.
        educationCertificates.add(loadFile);
      } catch (IOException e) {
        throw new RuntimeException(e);
      }
    });
    co.setEduCertificates(educationCertificates);
  }
  
  private COEducation setIdAndSave(COEducation coEdu){
    final long idSuffix = getCOEduSeqNum();
    final String id = Constants.COEduSeqName + idSuffix;
    coEdu.setId(id);
    return coEduRepo.save(coEdu);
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
