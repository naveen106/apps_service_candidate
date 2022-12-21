package com.koinworx.candidate.service.Impl;

import com.fasterxml.jackson.databind.annotation.JsonAppend;
import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.ProposeRequirement;
import com.koinworx.candidate.model.Requirement;
import com.koinworx.candidate.model.SequenceGenerator;
import com.koinworx.candidate.repository.ProposeRequirementRepository;
import com.koinworx.candidate.service.ProposeRequirementService;
import com.koinworx.candidate.service.RequirementModuleRestClient;
import org.apache.tomcat.util.bcel.classfile.Constant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class ProposeRequirementServiceImpl implements ProposeRequirementService {

    @Autowired
    private ProposeRequirementRepository proposeRequirementRepository;

    @Autowired
    private MongoOperations mongoOperations;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    RequirementModuleRestClient requirementModuleRestClient;
    
    
    

    @Override
    public ProposeRequirement saveProposedRequirement(ProposeRequirement proposeRequirement) {
        long lastSeqNumber = getCandidateRequirementSequenceNo();
        String id =  Constants.candidateRequirmentSeqName + lastSeqNumber;  //prefix + sequenceNumber
        proposeRequirement.setId(id);
        return proposeRequirementRepository.save(proposeRequirement);
    }

    @Override
    public List<ProposeRequirement> getProposedRequirement() {
        return proposeRequirementRepository.findAll();
    }

    @Override
    public ProposeRequirement getProposedRequirement(String id) {
        Optional<ProposeRequirement> findById = proposeRequirementRepository.findById(id);

        if (findById.isPresent()) {
            ProposeRequirement proposeCandidateEntity = findById.get();
            return proposeCandidateEntity;
        }
        return null;
    }

    @Override
    public List<ProposeRequirement> getCandidateRequirmentByCandidateId(String candidateId){
        Query query = new Query();
        query.addCriteria(Criteria.where("candidateId").is(candidateId));
        return mongoOperations.find(query,ProposeRequirement.class);
    }

    @Override
    public List<ProposeRequirement> getCandidateRequirmentByRequirementId(String requirementId){
        Query query = new Query();
        query.addCriteria(Criteria.where("requirementId").is(requirementId));
        return mongoOperations.find(query,ProposeRequirement.class);
    }

    @Override
    public List<ProposeRequirement> getCandidateRequirmentFirstName(String firstName){
//		Query query = new Query();
//		query.addCriteria(Criteria.where("firstName").regex(".*a-z.*","i"));
//		return mongoOperations.find(query,Candidate.class);

        Query query = new Query();
        query.addCriteria(Criteria.where("firstName").regex(firstName));
        List<ProposeRequirement> proposeRequirement = mongoTemplate.find(query,ProposeRequirement.class);
        return proposeRequirement;
    }

    @Override
    public List<Requirement> getRequirements(String requirementName, String candidateId){
    
        List<Requirement> allRequirements = requirementModuleRestClient.retreiveRequirementsByName(requirementName);

        Criteria criteria1 = Criteria.where("requirementName").is(requirementName);
        Criteria criteria2 = Criteria.where("candidateId").ne(candidateId);
        Criteria criteria = new Criteria().andOperator(criteria1,criteria2);
        Query query = new Query(criteria);
        
        List<ProposeRequirement> proposeRequirements = mongoOperations.find(query,ProposeRequirement.class);

        List<Requirement>filteredList = allRequirements.stream().
            filter(r -> proposeRequirements.stream().
                //if requirement name matches and candidateId doesn't
                anyMatch(pr -> pr.getRequirementName().equals(r.getRequirementName()) && !pr.getCandidateId().equals(candidateId))
            )
            .collect(Collectors.toList());
        
        return filteredList;
        
    }


    @Override
    public long getCandidateRequirementSequenceNo() {
        
        final long increaseBy = 1;

        Query query = new Query(Criteria.where("candidateRequirmentSeqName").is(Constants.candidateRequirmentSeqName));
        Update update = new Update().inc("candidateRequirementSeqNum", increaseBy);

        FindAndModifyOptions options  = new FindAndModifyOptions();
        options.returnNew(true);
        options.upsert(true);

        SequenceGenerator count = mongoOperations.findAndModify(query, update, options, SequenceGenerator.class);

        return !Objects.isNull(count)? count.getCandidateRequirementSeqNum() : increaseBy;

    }

    @Override
    public void updateProposeRequirement(ProposeRequirement proposeRequirement){
        Query query = new Query(Criteria.where("id").is(proposeRequirement.getId()));
        ProposeRequirement dbProposeRequirement = mongoOperations.findOne(query,ProposeRequirement.class);

        if(dbProposeRequirement != null){
            proposeRequirementRepository.save(proposeRequirement);
        }
    }

    @Override
    public void deleteProposeRequirement (ProposeRequirement  proposeRequirement ){
        Query query = new Query(Criteria.where("id").is(proposeRequirement.getId()));
        ProposeRequirement  dbProposeRequirement  = mongoOperations.findOne(query, ProposeRequirement .class);

        if(dbProposeRequirement != null){
            proposeRequirementRepository.deleteById(proposeRequirement .getId());
        }
    }




}
