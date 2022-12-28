package com.koinworx.candidate.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.koinworx.candidate.exception.ErrorDetails;
import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.ProposeRequirement;
import com.koinworx.candidate.model.Requirement;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.service.CandidateService;
import com.koinworx.candidate.service.FileService;
import com.koinworx.candidate.service.ProposeRequirementService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.unbrokendome.jackson.beanvalidation.BeanValidationModule;
import org.springframework.web.bind.annotation.CrossOrigin;

import javax.validation.Validation;
import javax.validation.ValidatorFactory;
import java.io.IOException;
import java.util.Date;
import java.util.List;

@RestController
@Validated
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/candidate")
public class CandidateController {
	Logger logger = LoggerFactory.getLogger(CandidateController.class);
	@Autowired
	private CandidateService candidateService;
	@Autowired
	private FileService fileService;
	@Autowired
	private MongoTemplate mongoTemplate;

	@Autowired
	ProposeRequirementService proposeRequirementService;
	
	@Autowired
	private CandidateRepository candidateRepository;
	@PostMapping("/add")
	public Candidate saveCandidate(@RequestParam("candidate") String candidate, @RequestParam("file")MultipartFile file) throws IOException{
		ValidatorFactory factory = Validation.byDefaultProvider().configure().buildValidatorFactory();
		BeanValidationModule module = new BeanValidationModule(factory);
		ObjectMapper mapper = new ObjectMapper().registerModule(module);
		Candidate candidateEntity = mapper.readValue(candidate, Candidate.class);
		String fileId = fileService.addFile(file);
		candidateEntity.setFileId(fileId);
		candidateEntity.setCreatedDate(candidateService.getCurrentDate());
		return candidateService.saveCandidate(candidateEntity);
	}
	@GetMapping("/list")
	public List<Candidate> getCandidates() {
		return candidateService.getCandidate();
	}



	@GetMapping("/{id}")
	public Candidate getCandidate(@PathVariable("id") String id) {
		return candidateService.getCandidate(id);
	}
//	@GetMapping("/search/requirementName/cadidateId")
//	public List<Candidate> getCandidateName(@PathVariable("firstName") String firstName, @PathVariable("reqId") String reqId){
//
//		return candidateService.getCandidateName(firstName, reqId);
//	}
//
	@GetMapping("/{candidateId}/{requirementName}")
	public List<Requirement> getRequirements(@PathVariable("requirementName") String requirementName, @PathVariable("candidateId") String candidateId){
			return candidateService.getRequirements(requirementName, candidateId);
	}

	//to be called by Requirement module webClient.
	@GetMapping("/getCanByName/{candidateName}")
	public List<Candidate> getAllCandidates(@PathVariable("candidateName") String candidateName) {
		return candidateService.getCandidateByFirstName(candidateName);
	}
	
	@GetMapping("/search")
	public ResponseEntity<ErrorDetails> getCandidateName(){

		String errorMessageDescription = "please Enter first letter";
		ErrorDetails errorDetails = new ErrorDetails(new Date(), errorMessageDescription);
		return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);

	}
	
	@GetMapping("/propose/{reqId}/{candidateName}")
	public List<Candidate>getNonProposedCandidates(@PathVariable("reqId") String reqId, @PathVariable("candidateName") String candidateName){
		return candidateService.getNonProposedCandidates(reqId, candidateName);
	}
	
	@GetMapping("/search/{firstName}")
	public List<Candidate> getCandidateByFirstName(@PathVariable("firstName") String firstName){
		return candidateService.getCandidateByFirstName(firstName);
	}
	
	@PutMapping("/update")
	@ResponseBody
	public String updateCandidate(@RequestBody Candidate candidate){
		if(candidate == null)
			 return "candidate must not be null";
		candidateService.updateCandidate(candidate);
		return "Candidate Updated successfully";
	}
	
	@DeleteMapping("/remove")
	@ResponseBody
	public String deleteCandidate(@RequestBody Candidate candidate){
		if(candidate == null)
			return "Candidate must not be null";
		candidateService.deleteCandidate(candidate);
		return "Candidate deleted successfully";
	}
	
	
	
	
}
