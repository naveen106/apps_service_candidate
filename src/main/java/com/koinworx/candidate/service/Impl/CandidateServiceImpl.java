package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.ProposeRequirement;
import com.koinworx.candidate.model.SequenceGenerator;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.service.CandidateService;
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
	public List<Candidate> getCandidateName(String firstName, String reqId){
//		Query query = new Query();
//		query.addCriteria(Criteria.where("firstName").regex(".*a-z.*","i"));
//		return mongoOperations.find(query,Candidate.class);
//
//		Query query = new Query();
//		query.addCriteria(Criteria.where("firstName").regex("^"+firstName));
//		List<Candidate> users = mongoTemplate.find(query,Candidate.class);
//		logger.info("users_"+users.toString());
//		return users;
		
		
		Criteria criteria1 = Criteria.where("firstName").regex(firstName);
		Criteria criteria2 = Criteria.where("requirementId").ne(reqId);
		Criteria criteria = new Criteria().andOperator(criteria1,criteria2);
		
		final Query query = new Query(criteria);
		final List<ProposeRequirement> pr = mongoOperations.find(query, ProposeRequirement.class);
		
		final List<Candidate> candidates = new ArrayList<>();
		for(ProposeRequirement proposeReq : pr){
			Optional<Candidate> candidate = candidateRepository.findById(proposeReq.getCandidateId());
			candidate.ifPresent(candidates::add);
		}
		return candidates;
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
