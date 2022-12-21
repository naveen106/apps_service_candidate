package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.service.CandidateService;
import com.koinworx.candidate.service.RequirementModuleRestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class CandidateServiceImpl implements CandidateService {
	Logger logger = LoggerFactory.getLogger(CandidateService.class);

	@Autowired private CandidateRepository candidateRepository;
	@Autowired
	private MongoOperations mongoOperations;

	@Autowired
	private MongoTemplate mongoTemplate;
	
	@Autowired
	RequirementModuleRestClient requirementModuleRestClient;
	
	@Override
	public Candidate saveCandidate(Candidate candidate){
		long lastSeqNumber = getCandidateSequenceNo();
		String id =  Constants.candidateSeqName + lastSeqNumber;  //prefix + sequenceNumber
		candidate.setId(id);
		return candidateRepository.save(candidate);
	}

	@Override
	public List<Candidate> getCandidate() {
		return candidateRepository.findAll();
	}

	@Override
	public Candidate getCandidate(String id) {
		Optional<Candidate> findById = candidateRepository.findById(id);

		if (findById.isPresent()) {
			Candidate candidateEntity = findById.get();
			return candidateEntity;
		}
		return null;
	}
	
	@Override
	public List<Requirement> getRequirements(String requirementName, String candidateId) {
		
		List<Requirement>list = requirementModuleRestClient.retreiveRequirementsByName(requirementName);
		
		Criteria criteria1 = Criteria.where("requirementName").regex(requirementName);
		Criteria criteria2 = Criteria.where("candidateId").ne(candidateId);
		Criteria criteria = new Criteria().andOperator(criteria1,criteria2);
		
		Query query = new Query(criteria);
		List<ProposeRequirement> proposeRequirements = mongoOperations.find(query,ProposeRequirement.class);
		List<String> reqIds = new ArrayList<>();
		
		for(ProposeRequirement proposeRequirement : proposeRequirements){
			reqIds.add(proposeRequirement.getRequirementId());
		}
		
		
		
	}
	
	@Override
	public List<Candidate> getCandidateByFirstName(String firstName){
//		Query query = new Query();
//		query.addCriteria(Criteria.where("firstName").regex(".*a-z.*","i"));
//		return mongoOperations.find(query,Candidate.class);

		Query query = new Query();
		query.addCriteria(Criteria.where("firstName").regex("^"+firstName));
		List<Candidate> candidate = mongoTemplate.find(query,Candidate.class);
		logger.info("users_"+candidate.toString());
		return candidate;

	}

	@Override
	public long getCandidateSequenceNo() {
		
		final long increaseBy = 1;
		
		Query query = new Query(Criteria.where("candidateSeqName").is(Constants.candidateSeqName));
		Update update = new Update().inc("candidateSeqNum", increaseBy);
		
		FindAndModifyOptions options  = new FindAndModifyOptions();
		options.returnNew(true);
		options.upsert(true);
		
		SequenceGenerator count = mongoOperations.findAndModify(query, update, options, SequenceGenerator.class);
		
		return !Objects.isNull(count)? count.getCandidateSeqNum() : increaseBy;
		
	}
	
	@Override
	public void updateCandidate(Candidate candidate) {
		Query query = new Query(Criteria.where("id").is(candidate.getId()));
		Candidate dbCandidate = mongoOperations.findOne(query,Candidate.class);
		
		if(dbCandidate != null)
			candidateRepository.save(candidate);
	}
	
	@Override
	public void deleteCandidate(Candidate candidate) {
		Query query = new Query(Criteria.where("id").is(candidate.getId()));
		Candidate dbCandidate = mongoOperations.findOne(query,Candidate.class);
		
		if(dbCandidate != null)
			candidateRepository.deleteById(candidate.getId());
	}
	
	@Override
	public String getCurrentDate() {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		Date date = new Date();
		return formatter.format(date);
	}

}
