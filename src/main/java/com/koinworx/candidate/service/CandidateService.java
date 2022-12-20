package com.koinworx.candidate.service;

import java.security.Principal;
import java.util.List;

import com.koinworx.candidate.model.Candidate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

public interface CandidateService {
	Logger logger = LoggerFactory.getLogger(CandidateService.class);

	public Candidate saveCandidate(Candidate candidate);

	public List<Candidate> getCandidate();

	public Candidate getCandidate(String id);
	public List<Candidate> getCandidateByName(String firstName, String reqId);
	
	public void updateCandidate(Candidate candidate);
	
	public void deleteCandidate(Candidate candidate);
  
  List<Candidate> getCandidateName(String firstName);
  
  public long getCandidateSequenceNo();

	public String getCurrentDate();
}
