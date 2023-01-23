package com.koinworx.candidate.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.koinworx.candidate.model.CandidateOnboarding;
import com.koinworx.candidate.service.COEducationService;
import com.koinworx.candidate.service.COExperienceService;
import com.koinworx.candidate.service.CandidateOnboardingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.unbrokendome.jackson.beanvalidation.BeanValidationModule;

import javax.validation.Validation;
import javax.validation.ValidatorFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:3002", "http://localhost:3003"})
@RequestMapping(value = "candidate/onboarding")
public class CandidateOnboardingController {
  
  @Autowired CandidateOnboardingService coService;
  @Autowired COExperienceService coExperienceService;
  @Autowired COEducationService coEducationService;
  @Autowired
  MongoOperations mongoOperations;
  
  @GetMapping("/list")
  public List<CandidateOnboarding> getAll(){
    return coService.getAll();
  }
  
  @GetMapping("/{id}")
  public CandidateOnboarding getById(@PathVariable("id") String id){
    return coService.getById(id);
  }

  @GetMapping("/search/doc/candidateId/{candidateId}")
  public ResponseEntity<Map<String, Object>> getByCandidateId(@PathVariable("candidateId") String candidateId) {
    Query query = new Query();
    query.addCriteria(Criteria.where("candidateId").is(candidateId));
    query.fields().include("documents").include("expCertificates").include("eduCertificates");
    CandidateOnboarding candidateOnboarding = mongoOperations.findOne(query, CandidateOnboarding.class);
    if(candidateOnboarding == null) {
      return ResponseEntity.notFound().build();
    }
    Map<String, Object> onboardingDetails = new HashMap<>();
    onboardingDetails.put("documents", candidateOnboarding.getDocuments());
    onboardingDetails.put("expCertificates", candidateOnboarding.getExpCertificates());
    onboardingDetails.put("eduCertificates", candidateOnboarding.getEduCertificates());
    return ResponseEntity.ok(onboardingDetails);
  }


  @PostMapping("/save")
  public CandidateOnboarding saveFormData(
    @RequestParam("co") String co,
    @RequestParam(value = "expFileList", required = false) ArrayList<MultipartFile> expFileList,
    @RequestParam(value = "eduFileList", required = false) ArrayList<MultipartFile> eduFileList,
    @RequestParam(value = "docsList", required = false) ArrayList<MultipartFile> docsList
  )throws IOException {
  
    ValidatorFactory factory = Validation.byDefaultProvider().configure().buildValidatorFactory();
    BeanValidationModule module = new BeanValidationModule(factory);
    ObjectMapper mapper = new ObjectMapper().registerModule(module);
  
    //making object of the provided string 'co'
    CandidateOnboarding co2 = mapper.readValue(co, CandidateOnboarding.class);
    //System.out.println("\n\nThis object is in OnboardingController \"co2\":\n"+co2+"\n\n");
    
    coService.addDocuments(co2, docsList);
    coExperienceService.saveExperience(co2, expFileList);
    coEducationService.saveEducation(co2, eduFileList);
    
    coService.save(co2,false);
    return co2;
  }
  
  
  
  @PostMapping("/submit")
  @ResponseBody
  public Object submitFormData(
      @RequestParam("co") String co,
      @RequestParam(value = "expFileList", required = false) ArrayList<MultipartFile> expFileList,
      @RequestParam(value = "eduFileList", required = false) ArrayList<MultipartFile> eduFileList,
      @RequestParam(value = "docsList", required = false) ArrayList<MultipartFile> docsList
  )throws IOException{
    
    ValidatorFactory factory = Validation.byDefaultProvider().configure().buildValidatorFactory();
    BeanValidationModule module = new BeanValidationModule(factory);
    ObjectMapper mapper = new ObjectMapper().registerModule(module);
  
    //making object of the provided string 'co'
    CandidateOnboarding co2 = mapper.readValue(co, CandidateOnboarding.class);
    
    if(coService.alreadyExists(co2))
      return "Form already submitted.";
      
    coService.addDocuments(co2, docsList);
    coExperienceService.saveExperience(co2, expFileList);
    coEducationService.saveEducation(co2,eduFileList);
  
    coService.save(co2, true); //submit = true
    
    if(co2.getSubmitted())
      return "Form submitted successfully!";
    
    return "Something went wrong, please try again.";
  }

}
