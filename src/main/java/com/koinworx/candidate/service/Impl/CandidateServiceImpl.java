package com.koinworx.candidate.service.Impl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.service.CandidateService;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class CandidateServiceImpl implements CandidateService {
	Logger logger = LoggerFactory.getLogger(CandidateService.class);
	@GetMapping("/test")
	public String hello(){
		logger.info ("in info");
		logger.debug (" debug happened");
		logger.warn ("in warn");
		return "Hello logger";
	}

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
