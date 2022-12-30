package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.repository.ProposeRequirementRepository;
import com.koinworx.candidate.service.CandidateService;
import com.koinworx.candidate.service.RequirementModuleRestClientService;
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
import java.util.stream.Collectors;

@Service
public class CandidateServiceImpl implements CandidateService {
	Logger logger = LoggerFactory.getLogger(CandidateService.class);

	@Autowired private CandidateRepository candidateRepository;
	@Autowired
	private MongoOperations mongoOperations;

	@Autowired
	private MongoTemplate mongoTemplate;
	
	@Autowired
	ProposeRequirementRepository proposeRequirementRepository;
	
	@Autowired
	RequirementModuleRestClientService requirementModuleRestClientService;
	
	@Override
	public Candidate saveCandidate(Candidate candidate){
		long lastSeqNumber = getCandidateSequenceNo();
		String id =  Constants.candidateSeqName + lastSeqNumber;  //prefix + sequenceNumber
		candidate.setId(id);
		return candidateRepository.save(candidate);
	}

	@Override
	public List<Candidate> getCandidate() {
		Query query = new Query(Criteria.where("deleted").is(false));
		List<Candidate> candidateList = mongoOperations.find(query, Candidate.class);
		return candidateList;
	}

	@Override
	public Candidate getCandidate(String id) {
		Optional<Candidate> findById = candidateRepository.findById(id);
		if (findById.isPresent()) {
			Candidate candidateEntity = findById.get();
			if (candidateEntity.getDeleted()==false)
			return candidateEntity;

		}
		return null;
	}

	@Override
	public List<Candidate> getNonProposedCandidates(String reqId, String candidateName) {
		
		List<Candidate>allCandidates = getCandidateByFirstName(candidateName);
		List<ProposeCandidate> proposedCandidates = requirementModuleRestClientService.getAllProposedCandidatesByName(candidateName);
		
		
		//1- collect candidate in list if it's not present in proposeCandidate collection
		//2- OR if present, then check if it doesn't have the requirementId, only then collect it to final candidate list.
		
		return allCandidates.stream().filter(candidate ->
				proposedCandidates.stream().noneMatch(pc->pc.getCandidateId().equals(candidate.getId()))
				|| proposedCandidates.stream().anyMatch(pc->pc.getCandidateId().equals(candidate.getId()) && !pc.getRequirementId().equals(reqId))
		).collect(Collectors.toList());
		
		
		//same as above, but this also checks for null pointer exception.
		
//		return allCandidates.stream().filter(candidate ->
//				Optional.ofNullable(candidate.getId())
//						.map(id -> proposedCandidates.stream().noneMatch(pc -> pc.getCandidateId().equals(id)))
//						.orElse(false)
//						|| proposedCandidates.stream().anyMatch(pc ->
//						Optional.ofNullable(pc.getCandidateId())
//								.map(pcId -> pcId.equals(candidate.getId()) && !pc.getRequirementId().equals(reqId))
//								.orElse(false)
//				)
//		).collect(Collectors.toList());
//
	
	}
	
	@Override
	public List<Requirement> getRequirements(String requirementName, String candidateId){

		List<Requirement> requirements = requirementModuleRestClientService.retrieveRequirementsByName(requirementName);
		Criteria criteria1 = Criteria.where("requirementName").regex(requirementName);
		Criteria criteria2 = Criteria.where("deleted").is(false);
		Criteria criteria = new Criteria().andOperator(criteria1,criteria2);
		Query query = new Query(criteria);
		query.fields().include("requirementId", "candidateId");

		List<ProposeRequirement> proposedRequirements = mongoOperations.find(query, ProposeRequirement.class);

		if(proposedRequirements.size()==0)
			return requirements;

		// 1- Collect requirements who are not present in the proposedRequirements list
		// 2- Collect requirements who are present in the proposedRequirements list, but don't have the same candidateId
		List<Requirement> filteredRequirements = requirements.stream()
				.filter(requirement -> proposedRequirements.stream()
						.noneMatch(pr -> pr.getRequirementId().equals(requirement.getId())) ||
						proposedRequirements.stream()
								.anyMatch(pr -> pr.getRequirementId().equals(requirement.getId()) && !pr.getCandidateId().equals(candidateId)))
				.collect(Collectors.toList());

		return filteredRequirements;
	}


	@Override
	public List<Candidate> getCandidateByFirstName(String firstName){
		Criteria criteria1=Criteria.where("firstName").regex(firstName);
		Criteria criteria2 = Criteria.where("deleted").is(false);
		Criteria criteria = new Criteria().andOperator(criteria1,criteria2);
		Query query = new Query(criteria);
		return mongoOperations.find(query, Candidate.class);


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
		Candidate dbCandidate = mongoOperations.findOne(query, Candidate.class);

		if (dbCandidate != null) {
			dbCandidate.setDeleted(true);
			candidateRepository.save(dbCandidate);
		}
	}
	@Override
	public String getCurrentDate() {
		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		Date date = new Date();
		return formatter.format(date);
	}

}
