package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.OnboardingCandidate;
import com.koinworx.candidate.repository.OnboardingCandidateRepository;
import com.koinworx.candidate.service.OnboardingCandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;

import javax.validation.Valid;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@RestController
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:3002", "http://localhost:3003"})
@RequestMapping("candidate/onboarding_candidate")
public class OnboardingCandidateController {

    @Autowired
    private OnboardingCandidateService onboardingCandidateService;

    @Autowired
    private OnboardingCandidateRepository onboardingCandidateRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private RestTemplate restTemplate;


    @PostMapping("/add")
    public OnboardingCandidate saveOnboardingCandidate(@Valid @RequestBody OnboardingCandidate onboardingCandidate){
        return onboardingCandidateService.saveOnboardingCandidate(onboardingCandidate);
    }

    @GetMapping("/list")
    public List<OnboardingCandidate> getOnboardingCandidate(){
        return onboardingCandidateService.getOnboardingCandidate();
        //  List list = restTemplate.getForObject("http://localhost:8083/proposed/list", List.class);        //return list;
    }

    @GetMapping("/{id}")
    public Object getOnboardingCandidateById(@PathVariable("id") String id) {
        return onboardingCandidateService.getOnboardingCandidateById(id);
      //  Object list =  restTemplate.getForObject(
        //        "http://localhost:8083/proposed/list/"+id,Object.class);
        //return list;
    }

    @GetMapping("/search_requirementId/{requirementId}")
    public List<OnboardingCandidate> getOnboardingCandidateByrequirementId(@PathVariable("requirementId") String requirementId) {
      //  List list =  restTemplate.getForObject(
              //  "http://localhost:8083/proposed/search_requirementId/"+requirementId,List.class);
     //   System.out.println(list);
       // return list;
        return onboardingCandidateService.getOnboardingCandidateByRequirementId(requirementId);
    }

    @GetMapping("/search_candidateId/{candidateId}")
    public List<OnboardingCandidate> getOnboardingCandidateBycandidateId(@PathVariable("candidateId") String candidateId) {
       // List list =  restTemplate.getForObject(
         //       "http://localhost:8083/proposed/search_candidateId/"+candidateId,List.class);
        //System.out.println(list);
       // return list;
        return onboardingCandidateService.getOnboardingCandidateByCandidateId(candidateId);
    }



    @GetMapping("/search_firstName/{firstName}/{requirementId}")
    public List<OnboardingCandidate> getOnboardingCandidateByFirstName(@PathVariable("firstName") String firstName,@PathVariable("requirementId") String requirementId) {
       // List list =  restTemplate.getForObject(
              //  "http://localhost:8083/proposed/search_firstName/"+firstName,List.class);
      //  return list;
        return onboardingCandidateService.getOnboardingCandidateFirstName(firstName,requirementId);

    }
    
    @GetMapping("/completedBGC/{fullName}")
    public List<OnboardingCandidate> getBGCStatusCompleteCandidatesByName(@PathVariable("fullName") String fullName){
        return onboardingCandidateService.getCandidatesWithBGC_Completed(fullName);
    }

  /*  @GetMapping("/search_lastName/{lastName}")
    public List<OnboardingCandidate> getOnboardingCandidateByLastName(@PathVariable("lastName") String lastName) {
        List list =  restTemplate.getForObject(
                "http://localhost:8083/proposed/search_lastName/"+lastName,List.class);
        System.out.println(list);
        return list;
    }*/

    @PutMapping("/update")
    @ResponseBody
    public String updateOnboardingCandidate(@RequestBody OnboardingCandidate onboardingCandidate ){
        if(onboardingCandidate == null)
            return "OnboardingCandidate can't be null";
        onboardingCandidateService.updateOnboardingCandidate(onboardingCandidate);
        return "OnboardingCandidate Updated successfully";
    }

    @DeleteMapping("/remove")
    @ResponseBody
    public String deleteOnboardingCandidate(@RequestBody OnboardingCandidate onboardingCandidate ){
        if(onboardingCandidate == null)
            return "OnboardingCandidate can't be null";
        onboardingCandidateService.deleteOnboardingCandidate(onboardingCandidate);
        return "OnboardingCandidate Deleted successfully";
    }


}

