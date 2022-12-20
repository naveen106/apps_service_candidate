package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.ProposeRequirement;
import com.koinworx.candidate.repository.ProposeRequirementRepository;
import com.koinworx.candidate.service.ProposeRequirementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import javax.validation.Valid;
import java.util.List;


@RestController
@Validated
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/propose_requirement")
public class ProposeRequirementController {

    @Autowired
    private ProposeRequirementService proposeRequirementService;

    @Autowired
    private ProposeRequirementRepository proposeRequirementRepository;

    @Autowired
    private MongoOperations mongoOperations;

    @Autowired
    private MongoTemplate mongoTemplate;

    @PostMapping("/add")
    public ProposeRequirement saveProposedRequirement(@Valid @RequestBody ProposeRequirement proposeRequirement){
        return proposeRequirementService.saveProposedRequirement(proposeRequirement);
    }

    @GetMapping("/list")
    public List<ProposeRequirement> getProposedRequirement(){
        return proposeRequirementService.getProposedRequirement();
    }

    @GetMapping("/{id}")
    public ProposeRequirement getProposed(@PathVariable("id") String id) {
        return proposeRequirementService.getProposedRequirement(id);
    }


    @GetMapping("/search_candidateId/{candidateId}")
    public List<ProposeRequirement> getCandidateByCandidateId(@PathVariable("candidateId") String candidateId){
        return proposeRequirementService.getCandidateRequirmentByCandidateId(candidateId);
    }


    @GetMapping("/search_requirementId/{requirementId}")
    public List<ProposeRequirement> getCandidateByRequirementId(@PathVariable("requirementId") String requirementId){
        return proposeRequirementService.getCandidateRequirmentByRequirementId(requirementId);
    }

    @GetMapping("/search_firstName/{firstName}/")
    public List<ProposeRequirement> getCandidateRequirementFirstName(@PathVariable("firstName") String firstName){
        return proposeRequirementService.getCandidateRequirmentFirstName(firstName);
    }
    

//    @GetMapping("/{requirementName}/{candidateId}")
//    public List<ProposeRequirement> getCandidateByRequirementName(@PathVariable("requirementName") String requirementName, @PathVariable("candidateId") String candidateId){
//        return proposeRequirementService.getCandidateByRequirementName(requirementName, candidateId);
//    }

    @PutMapping("/update")
    @ResponseBody
    public String updateProposeRequirement(@RequestBody ProposeRequirement proposeRequirement ){
        if(proposeRequirement == null)
            return "proposeRequirement can't be null";
        proposeRequirementService.updateProposeRequirement(proposeRequirement);
        return null;
    }

    @DeleteMapping("/remove")
    @ResponseBody
    public String deleteProposeRequirement(@RequestBody ProposeRequirement proposeRequirement ){
        if(proposeRequirement == null)
            return "proposeRequirement can't be null";
        proposeRequirementService.deleteProposeRequirement(proposeRequirement);
        return null;
    }


}
