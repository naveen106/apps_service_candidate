package com.koinworx.candidate.controller;
import java.io.IOException;
import java.util.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.koinworx.candidate.model.COEducation;
import com.koinworx.candidate.model.COExperience;
import com.koinworx.candidate.model.CandidateOnboarding;
import com.koinworx.candidate.service.COEducationService;
import com.koinworx.candidate.service.COExperienceService;
import com.koinworx.candidate.service.CandidateOnboardingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.unbrokendome.jackson.beanvalidation.BeanValidationModule;

import javax.validation.Validation;
import javax.validation.ValidatorFactory;

@RestController
@RequestMapping(value = "candidate/onboarding")
public class CandidateOnboardingController {
  
  @Autowired CandidateOnboardingService coService;
  @Autowired COExperienceService coExperienceService;
  @Autowired COEducationService coEducationService;
  
  @PostMapping("/save")
  private CandidateOnboarding saveFormData(
    @RequestParam("CandidateOnboarding") String co,
//    ArrayList<COExperience> expList,
//    ArrayList<COEducation>eduList
    @RequestParam(value = "expFileList", required = false) ArrayList<MultipartFile> expFileList,
    @RequestParam(value = "eduFileList", required = false) ArrayList<MultipartFile> eduFileList
  
  )throws IOException {
  
    ValidatorFactory factory = Validation.byDefaultProvider().configure().buildValidatorFactory();
    BeanValidationModule module = new BeanValidationModule(factory);
    ObjectMapper mapper = new ObjectMapper().registerModule(module);
  
    //making object of the provided string 'co'
    CandidateOnboarding co2 = mapper.readValue(co, CandidateOnboarding.class);
  
    System.out.println("\n\n"+co2+"\n\n");
    
    CandidateOnboarding co3 = coExperienceService.saveExperience(co2, expFileList);
    CandidateOnboarding co4 = coEducationService.saveEducation(co3,eduFileList);
    coService.save(co4);
    return co4;
    //return co4;
  }
  
  @PostMapping("/submit") @ResponseBody
  private Object submitFormData(@RequestBody CandidateOnboarding co){
    //return "true" if submitted previously, "false" if already submitted once
    if(coService.submit(co))
      return "Form submitted successfully!";
    
    return "Form already submitted!";
  }
  
}
