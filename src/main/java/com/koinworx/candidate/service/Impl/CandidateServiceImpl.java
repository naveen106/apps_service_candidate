package com.koinworx.candidate.service.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.service.CandidateService;

@Service
public class CandidateServiceImpl implements CandidateService {

	@Autowired
	private CandidateRepository candidateRepository;
	
	@Override
	public Candidate saveCandidate(Candidate candidate){
		return candidateRepository.save(candidate);
	}

	@Override
	public List<Candidate> getCandidate() {
		return candidateRepository.findAll();
	}

	@Override
	public Candidate getCandidate(Long id) {
		Optional<Candidate> findById = candidateRepository.findById(id);

		if (findById.isPresent()) {
			Candidate candidateEntity = findById.get();
			return candidateEntity;
		}
		return null;
	}

}
