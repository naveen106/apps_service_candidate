package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;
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
import java.util.Optional;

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
    experiences.forEach(coExperience -> {
      Optional<COExperience> experience = coExpRepo.findById(coExperience.getId());
      if(!experience.isPresent())
        setIdAndSave(coExperience);
    });
    co.setExpList(experiences); //set saved experiences
    
  }
  private void addExpCertificates(CandidateOnboarding co, ArrayList<MultipartFile> expFileList )throws IOException{
    
    if(expFileList == null)return;
    ArrayList<LoadFile> experienceCertificates = new ArrayList<>();
    expFileList.parallelStream().forEach(file -> {
      try {
        LoadFile loadFile = new LoadFile();
        loadFile.setFileId(fileService.addFile(file));
        loadFile.setFilename(file.getOriginalFilename());
        loadFile.setFileType(file.getContentType());
        loadFile.setDocumentType("Experience"); //we should not use hard coded value, but just using it for now.
        experienceCertificates.add(loadFile);
      } catch (IOException e) {
        throw new RuntimeException(e);
      }
    });
    co.setExpCertificates(experienceCertificates);
  }
  
  private COExperience setIdAndSave(COExperience coExp){
    final long idSuffix = getCOExpSequenceNo();
    final String id = Constants.COExpSeqName + idSuffix;
    coExp.setId(id);
    return coExpRepo.save(coExp);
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
