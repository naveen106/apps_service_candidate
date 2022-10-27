package com.koinworx.candidate.controller;

import java.io.IOException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.service.CandidateService;
import com.koinworx.candidate.service.FileService;

@RestController
@RequestMapping("/candidate")
public class CandidateController {
	Logger logger = LoggerFactory.getLogger(CandidateController.class);

	@GetMapping("/test")
    public String log(){
		logger.info ("in info");
		logger.debug (" debug happened");
		logger.warn ("in warn");
		return "Hello logger";
	}
		@Autowired
	private CandidateService candidateService;


	@Autowired
	private FileService fileService;
	
	@PostMapping("/add")
	public Candidate saveCandidate(@RequestParam("candidate") String candidate, @RequestParam("file")MultipartFile file) throws IOException{
		
		ObjectMapper mapper = new ObjectMapper();
		Candidate candidateEntity = mapper.readValue(candidate, Candidate.class);
		String fileId = fileService.addFile(file);
		candidateEntity.setFileId(fileId);
		return candidateService.saveCandidate(candidateEntity);
	}
	
	@GetMapping("/list")
	public List<Candidate> getCandidates() {
		return candidateService.getCandidate();
	}
	
	@GetMapping("/list/{id}")
	public Candidate getCandidate(@PathVariable("id") Long id) {
		return candidateService.getCandidate(id);
	}
	
}
