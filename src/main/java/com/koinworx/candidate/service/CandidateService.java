package com.koinworx.candidate.service;

import java.util.List;

import com.koinworx.candidate.model.Candidate;

public interface CandidateService {

	public Candidate saveCandidate(Candidate candidate);

	public List<Candidate> getCandidate();

	public Candidate getCandidate(Long id);
	
	public long getCandidateSequenceNo();
}
