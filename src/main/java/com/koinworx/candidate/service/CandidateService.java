package com.koinworx.candidate.service;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.Requirement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public interface CandidateService {
	Logger logger = LoggerFactory.getLogger(CandidateService.class);

	public Candidate saveCandidate(Candidate candidate);

	public List<Candidate> getCandidate();

	public Candidate getCandidate(String id);
	
	
	
	public List<Candidate> getCandidateByFirstName(String firstName);
	
	List<Candidate>getNonProposedCandidates(String reqId, String candidateName);
	public Candidate updateCandidate(Candidate candidate);
	
	public void deleteCandidate(Candidate candidate);
  
  public long getCandidateSequenceNo();

	public String getCurrentDate();
  
  List<Requirement> getRequirements(String requirementName, String candidateId);

}
