package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.OnboardingCandidate;
import com.koinworx.candidate.model.SequenceGenerator;
import com.koinworx.candidate.repository.OnboardingCandidateRepository;
import com.koinworx.candidate.service.OnboardingCandidateService;
//import org.apache.catalina.authenticator.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.springframework.data.mongodb.core.aggregation.Aggregation.match;
import static org.springframework.data.mongodb.core.aggregation.Aggregation.project;

@Service
public class OnboardingCandidateServiceImpl implements OnboardingCandidateService {

    @Autowired
    private OnboardingCandidateRepository onboardingCandidateRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private MongoOperations mongoOperations;

    @Autowired
    private RestTemplate restTemplate;



    @Override
    public OnboardingCandidate saveOnboardingCandidate(OnboardingCandidate onboardingCandidate){
        long lastSeqNumber = getOnboardingCandidateSequenceNo();
        String id =  Constants.candidateOnboardingSeqName + lastSeqNumber;  //prefix + sequenceNumber
        onboardingCandidate.setId(id);
        return onboardingCandidateRepository.save(onboardingCandidate);
    }

    @Override
    public OnboardingCandidate getOnboardingCandidateById(String id){
        Optional<OnboardingCandidate> findById = onboardingCandidateRepository.findById(id);


        if (findById.isPresent()) {
            OnboardingCandidate onboardingCandidateEntity = findById.get();
            if (onboardingCandidateEntity.getDeleted()==false)
            return onboardingCandidateEntity;
        }
        return null;
    }

    @Override
    public List<OnboardingCandidate> getOnboardingCandidate() {
        Query query = new Query(Criteria.where("deleted").is(false));
        List<OnboardingCandidate> OnboardingCandidate  = mongoOperations.find(query, OnboardingCandidate.class);
        return OnboardingCandidate;

    }
    @Override
    public List<OnboardingCandidate> getOnboardingCandidateByRequirementId(String requirementId) {
        Criteria criteria1 = Criteria.where("requirementId").regex(requirementId);
        Criteria criteria2 = Criteria.where("deleted").is(false);
        Criteria criteria = new Criteria().andOperator(criteria1, criteria2);
        Query query = new Query(criteria);
        return mongoOperations.find(query, OnboardingCandidate.class);
    }


        @Override
    public List<OnboardingCandidate> getOnboardingCandidateByCandidateId(String candidateId){
            Criteria criteria1 = Criteria.where("candidateId").regex(candidateId);
            Criteria criteria2 = Criteria.where("deleted").is(false);
            Criteria criteria = new Criteria().andOperator(criteria1, criteria2);
            Query query = new Query(criteria);
            return mongoOperations.find(query, OnboardingCandidate.class);
        }


    @Override
    public List<OnboardingCandidate> getOnboardingCandidateFirstName(String firstName, String requirementId){
        Criteria criteria1 = Criteria.where("firstName").regex(firstName);
        Criteria criteria2 = Criteria.where("requirementId").is(requirementId);
        Criteria criteria3 = Criteria.where("deleted").is(false);
        Criteria criteria = new Criteria().andOperator(criteria1,criteria2,criteria3);
        Query query = new Query(criteria);
        return mongoOperations.find(query,OnboardingCandidate.class);
    }
    
    @Override
    public List<OnboardingCandidate> getCandidatesWithBGC_Completed(String fullName) {
        
        Criteria criteria1 = Criteria.where("firstName").regex(fullName);
        Criteria criteria2 = Criteria.where("lastName").regex(fullName);
        Criteria CRITERIA_1 = criteria1.orOperator(criteria2);
        Criteria CRITERIA_2 = Criteria.where("BGC").is("completed");
        
        Criteria criteria = new Criteria().andOperator(CRITERIA_1,CRITERIA_2);
        
        Query query = new Query(criteria1.orOperator(criteria2));
        return mongoTemplate.find(query, OnboardingCandidate.class);
    }
    
    @Override
    public long getOnboardingCandidateSequenceNo() {

        final long increaseBy = 1;

        Query query = new Query(Criteria.where("candidateOnboardingSeqName").is(Constants.candidateOnboardingSeqName));
        Update update = new Update().inc("candidateOnboardingSeqNum", increaseBy);

        FindAndModifyOptions options  = new FindAndModifyOptions();
        options.returnNew(true);
        options.upsert(true);

        SequenceGenerator count = mongoOperations.findAndModify(query, update, options, SequenceGenerator.class);

        return !Objects.isNull(count)? count.getCandidateOnboardingSeqNum() : increaseBy;

    }

    @Override
    public void updateOnboardingCandidate(OnboardingCandidate onboardingCandidate) {
        Query query = new Query(Criteria.where("id").is(onboardingCandidate.getId()));
        OnboardingCandidate dbOnboardingCandidate = mongoOperations.findOne(query, OnboardingCandidate.class);

        if (dbOnboardingCandidate!= null) {
            onboardingCandidateRepository.save(onboardingCandidate);
        }
    }

    @DeleteMapping("/remove")
    @ResponseBody
    public void deleteOnboardingCandidate(OnboardingCandidate onboardingCandidate) {
        Query query = new Query(Criteria.where("id").is(onboardingCandidate.getId()));
        OnboardingCandidate dbOnboardingCandidate = mongoOperations.findOne(query, OnboardingCandidate.class);

        if (dbOnboardingCandidate!= null) {
            dbOnboardingCandidate.setDeleted(true);
            onboardingCandidateRepository.save(dbOnboardingCandidate);
        }
    }

    }
