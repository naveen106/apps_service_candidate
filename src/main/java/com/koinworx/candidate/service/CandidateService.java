package com.koinworx.candidate.service;

import java.security.Principal;
import java.util.List;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.Requirement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

public interface CandidateService {
	Logger logger = LoggerFactory.getLogger(CandidateService.class);

	public Candidate saveCandidate(Candidate candidate);

	public List<Candidate> getCandidate();

	public Candidate getCandidate(String id);
	
	
	
	public List<Candidate> getCandidateByFirstName(String firstName);
	
	List<Candidate>getNonProposedCandidates(String reqId, String candidateName);
	public void updateCandidate(Candidate candidate);
	
	public void deleteCandidate(Candidate candidate);
  
  public long getCandidateSequenceNo();

	public String getCurrentDate();
  
  List<Requirement> getRequirements(String requirementName, String candidateId);

	public void updateFile(Candidate candidate);
}
