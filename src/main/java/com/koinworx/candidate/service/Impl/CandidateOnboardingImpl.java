package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.COEducation;
import com.koinworx.candidate.model.COExperience;
import com.koinworx.candidate.model.CandidateOnboarding;
import com.koinworx.candidate.repository.CandidateOnboardingRepository;
import com.koinworx.candidate.service.CandidateOnboardingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CandidateOnboardingImpl implements CandidateOnboardingService {
  
  @Autowired
  CandidateOnboardingRepository coRepo;
  
  @Autowired
  MongoOperations mongoOperations;
  
  @Override
  public CandidateOnboarding save(CandidateOnboarding co) {
    
    Query query = new Query(Criteria.where("referenceId").is(co.getReferenceId()));
    CandidateOnboarding co2 = mongoOperations.findOne(query, CandidateOnboarding.class);
  
    //if there is no document, create one.
    if(Objects.isNull(co2)) {
      coRepo.save(co);
      return co;
    }
    
    co.setReferenceId(co2.getReferenceId()); //set id
    
    //if provided experienceList is not null
    if(co.getExpList() != null)
      setExperienceList(co, co2);
  
    //if provided educationList is not null
    if(co.getEduList() != null)
      setEducationList(co,co2);
    
    System.out.println("\n\n"+co+"\n\n");
    
    coRepo.save(co);
    return co;
  }
  
  private void setExperienceList(CandidateOnboarding co1, CandidateOnboarding co2){
    ArrayList<COExperience> expList = (co2.getExpList() == null)? new ArrayList<>() : co2.getExpList();
    expList.addAll(co1.getExpList());
    co2.setExpList(expList);
  }
  private void setEducationList(CandidateOnboarding co1, CandidateOnboarding co2){
    ArrayList<COEducation> eduList = (co2.getEduList() == null)? new ArrayList<>() : co2.getEduList();
    eduList.addAll(co1.getEduList());
    co2.setEduList(eduList);
  }
  
  public boolean submit(CandidateOnboarding co){
    
    Query query = new Query(Criteria.where("referenceId").is(co.getReferenceId()));
    CandidateOnboarding co2 = mongoOperations.findOne(query, CandidateOnboarding.class);
  
    System.out.println( "\n\n" + co2 + "\n\n");
    
    //if already submitted
    if(!Objects.isNull(co2) && co2.getSubmitted())
      return false;
    
    co.setSubmitted(true);
    coRepo.save(co); //upsert;
    return true;
  }
  
  
  
}
