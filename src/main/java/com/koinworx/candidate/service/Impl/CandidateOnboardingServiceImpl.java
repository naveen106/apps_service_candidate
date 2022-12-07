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
public class CandidateOnboardingServiceImpl implements CandidateOnboardingService {
  
  @Autowired
  CandidateOnboardingRepository coRepo;
  
  @Autowired
  MongoOperations mongoOperations;
  
  @Override
  public CandidateOnboarding save(CandidateOnboarding co, boolean submit) {
    
    Query query = new Query(Criteria.where("referenceId").is(co.getReferenceId()));
    CandidateOnboarding co2 = mongoOperations.findOne(query, CandidateOnboarding.class);
    
    //if there is no document, create one.
    if(co2 == null) {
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
    
    //System.out.println("\n\n"+co+"\n\n");
    
    if(submit)
      co.setSubmitted(true);
    
    coRepo.save(co);
    return co;
  }
  
  private void setExperienceList(CandidateOnboarding providedCO, CandidateOnboarding mainCO){
    ArrayList<COExperience> expList = (mainCO.getExpList() == null)? new ArrayList<>() : mainCO.getExpList();
    expList.addAll(providedCO.getExpList());
    mainCO.setExpList(expList);
  }
  private void setEducationList(CandidateOnboarding providedCO, CandidateOnboarding mainCO){
    ArrayList<COEducation> eduList = (mainCO.getEduList() == null)? new ArrayList<>() : mainCO.getEduList();
    eduList.addAll(providedCO.getEduList());
    mainCO.setEduList(eduList);
  }
  
}
