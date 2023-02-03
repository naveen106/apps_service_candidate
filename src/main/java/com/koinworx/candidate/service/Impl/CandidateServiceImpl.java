package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.service.CandidateService;
import com.koinworx.candidate.service.Id_GeneratorService;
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
	RequirementModuleRestClientService requirementModuleRestClientService;
	
	@Autowired
	Id_GeneratorService id_generatorService;
	
	@Override
	public Candidate saveCandidate(Candidate candidate){
//		long lastSeqNumber = getCandidateSequenceNo();
//		String id =  Constants.candidateSeqName + lastSeqNumber;  //prefix + sequenceNumber
//		candidate.setId(id);
		final String fieldName = candidate.getClass().getSimpleName();
		ID_Generator id_generator = id_generatorService.findByFieldName(fieldName);
		if(id_generator != null){
			final String finalId = id_generator.getIdPrefix() + id_generatorService.getCurrentNumber(candidate);
			candidate.setId(finalId);
			return candidateRepository.save(candidate);
		}
		return null;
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
	public List<Requirement> getRequirements(String requirementName, String candidateId) {
			List<Requirement> requirements = requirementModuleRestClientService.retrieveRequirementsByName(requirementName);
			List<ProposeCandidate> proposeCandidates = requirementModuleRestClientService.getProposeCandidate(candidateId);
			System.out.println(".....................requirement name"+requirements+"..................");
			System.out.println(".........................proposeCandidate id"+proposeCandidates+"...............");
			if(proposeCandidates == null || proposeCandidates.size() == 0)
				return requirements;

			List<Requirement> filteredRequirements =  requirements.stream().filter(requirement ->
					proposeCandidates.stream().noneMatch(pc->pc.getRequirementId().equals(requirement.getId()))
			).collect(Collectors.toList());
		System.out.println(".....................requirement name"+filteredRequirements+"..................");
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
//		Query query = new Query(Criteria.where(ID_Generator.Fields.fieldName).is());

		Query query = new Query(Criteria.where("candidateSeqName").is(Constants.candidateSeqName));
		Update update = new Update().inc("candidateSeqNum", increaseBy);

		FindAndModifyOptions options  = new FindAndModifyOptions();
		options.returnNew(true);
		options.upsert(true);

		SequenceGenerator count = mongoOperations.findAndModify(query, update, options, SequenceGenerator.class);

		return !Objects.isNull(count)? count.getCandidateSeqNum() : increaseBy;
		
	}
	
	@Override
	public Candidate updateCandidate(Candidate candidate) {
		Query query = new Query(Criteria.where("id").is(candidate.getId()));
		Candidate dbCandidate = mongoOperations.findOne(query,Candidate.class);
		return dbCandidate != null ? candidateRepository.save(candidate) : null;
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
