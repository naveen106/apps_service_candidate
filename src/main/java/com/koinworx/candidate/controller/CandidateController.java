package com.koinworx.candidate.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

	@Autowired
	private CandidateService candidateService;
	
	@Autowired
	private FileService fileService;
	
	@PostMapping("/add")
	public Candidate saveCandidate(@RequestParam("candidate") String candidate, @RequestParam("file")MultipartFile file) throws IOException{
		
		ObjectMapper mapper = new ObjectMapper();
		Candidate candidateEntity = mapper.readValue(candidate, Candidate.class);

		ResponseEntity<?> responseEntity = new ResponseEntity<>(fileService.addFile(file), HttpStatus.OK);

		candidateEntity.setFileId(responseEntity.toString());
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