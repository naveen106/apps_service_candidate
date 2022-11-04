package com.koinworx.candidate.controller;

import java.io.IOException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.service.CandidateService;
import com.koinworx.candidate.service.FileService;
import org.unbrokendome.jackson.beanvalidation.BeanValidationModule;

import javax.validation.Valid;
import javax.validation.Validation;
import javax.validation.ValidatorFactory;

@RestController
@RequestMapping("/candidate")
public class CandidateController {
	Logger logger = LoggerFactory.getLogger(CandidateController.class);

		@Autowired
	private CandidateService candidateService;


	@Autowired
	private FileService fileService;

	@PostMapping("/new/candidate")
	public Candidate newCandidate(@Valid @RequestBody Candidate candidate) {
		return candidate;
	}
	@PostMapping("/add")
	public Candidate saveCandidate(@RequestParam("candidate") String candidate, @RequestParam("file")MultipartFile file) throws IOException{
		ValidatorFactory factory = Validation.byDefaultProvider().configure().buildValidatorFactory();
		BeanValidationModule module = new BeanValidationModule(factory);
		ObjectMapper mapper = new ObjectMapper().registerModule(module);
		Candidate candidateEntity = mapper.readValue(candidate, Candidate.class);
		String fileId = fileService.addFile(file);
		candidateEntity.setFileId(fileId);
		return candidateService.saveCandidate(candidateEntity);
	}
	
	@GetMapping("/list")
	public List<Candidate> getCandidates() {


		return candidateService.getCandidate();}

	@GetMapping("/list/{id}")
	public Candidate getCandidate(@PathVariable("id") Long id) {return candidateService.getCandidate(id);}
	
}
