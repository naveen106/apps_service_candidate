package com.koinworx.candidate.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.koinworx.candidate.helper.SuccessResponse;
import com.koinworx.candidate.model.CandidateOnboarding;
import com.koinworx.candidate.service.COEducationService;
import com.koinworx.candidate.service.COExperienceService;
import com.koinworx.candidate.service.CandidateOnboardingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.unbrokendome.jackson.beanvalidation.BeanValidationModule;

import javax.validation.Validation;
import javax.validation.ValidatorFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:3002", "http://localhost:3003"})
@RequestMapping(value = "/candidate/onboarding")
public class CandidateOnboardingController {
  
  @Autowired CandidateOnboardingService coService;
  @Autowired COExperienceService coExperienceService;
  @Autowired COEducationService coEducationService;
  
  @GetMapping("/list")
  public List<CandidateOnboarding> getAll(){
    return coService.getAll();
  }
  
  @GetMapping("/{id}")
  public CandidateOnboarding getById(@PathVariable("id") String id){
    return coService.getById(id);
  }

  @GetMapping("/search/documents/candidateId/{candidateId}")
  public ResponseEntity<Map<String, Object>> getDocByCandidateId(@PathVariable("candidateId") String candidateId) {
    return ResponseEntity.ok(coService.getDocByCandidateId(candidateId));
  }
  @GetMapping("/search/candidateId/{candidateId}")
  public CandidateOnboarding getByCandidateId(@PathVariable("candidateId")String candidateId){
    return coService.getByCandidateId(candidateId);
  }


  @PostMapping("/save")
  public SuccessResponse<CandidateOnboarding> saveFormData(
    @RequestParam("co") String co,
    @RequestParam(value = "expFileList", required = false) ArrayList<MultipartFile> expFileList,
    @RequestParam(value = "eduFileList", required = false) ArrayList<MultipartFile> eduFileList,
    @RequestParam(value = "docsList", required = false) ArrayList<MultipartFile> docsList,
    @RequestParam(value = "identityFileList", required = false) ArrayList<MultipartFile> identityFileList
  )throws IOException {
  
    ValidatorFactory factory = Validation.byDefaultProvider().configure().buildValidatorFactory();
    BeanValidationModule module = new BeanValidationModule(factory);
    ObjectMapper mapper = new ObjectMapper().registerModule(module);
  
    //making object of the provided string 'co'
    CandidateOnboarding co2 = mapper.readValue(co, CandidateOnboarding.class);
    //System.out.println("\n\nThis object is in OnboardingController \"co2\":\n"+co2+"\n\n");
    
    coService.addDocumentsAndIdentities(co2, docsList, identityFileList);
    coExperienceService.saveExperience(co2, expFileList);
    coEducationService.saveEducation(co2, eduFileList);
    
    return coService.save(co2,false);
    
  }
  
  
  
  @PostMapping("/submit")
  @ResponseBody
  public SuccessResponse<CandidateOnboarding> submitFormData(
      @RequestParam("co") String co,
      @RequestParam(value = "expFileList", required = false) ArrayList<MultipartFile> expFileList,
      @RequestParam(value = "eduFileList", required = false) ArrayList<MultipartFile> eduFileList,
      @RequestParam(value = "docsList", required = false) ArrayList<MultipartFile> docsList,
      @RequestParam(value = "identityFileList", required = false) ArrayList<MultipartFile> identityFileList
  )throws IOException{
    
    ValidatorFactory factory = Validation.byDefaultProvider().configure().buildValidatorFactory();
    BeanValidationModule module = new BeanValidationModule(factory);
    ObjectMapper mapper = new ObjectMapper().registerModule(module);
  
    //making object of the provided string 'co'
    CandidateOnboarding co2 = mapper.readValue(co, CandidateOnboarding.class);
    
    if(coService.alreadyExists(co2)) {
      SuccessResponse<CandidateOnboarding>response = new SuccessResponse<>();
      response.setResponseMessage("Form already submitted.");
      return response;
    }
      
    coService.addDocumentsAndIdentities(co2, docsList, identityFileList);
    coExperienceService.saveExperience(co2, expFileList);
    coEducationService.saveEducation(co2,eduFileList);
  
    return coService.save(co2, true); //submit = true
    
//    if(co2.getSubmitted())
//      return "Form submitted successfully!";
//
//    return "Something went wrong, please try again.";
  }

}
