package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;
import com.koinworx.candidate.repository.InterviewRepository;
import com.koinworx.candidate.service.GenericModuleRestClient;
import com.koinworx.candidate.service.InterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class InterviewServiceImpl implements InterviewService {

    @Autowired
    private InterviewRepository interviewRepository;

    @Autowired
    GenericModuleRestClient genericModuleRestClient;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private MongoOperations mongoOperations;
    @Autowired
    private RequirementModuleRestClientServiceImpl requirementModuleRestClientService;

    @Override
    public Interview saveInterview(Interview interview){
        long lastSeqNumber = getInterviewSequenceNo();
        String id =  Constants.interviewSeqName + lastSeqNumber;  //prefix + sequenceNumber
        interview.setId(id);
        return interviewRepository.save(interview);
    }

    @Override
    public List<Interview> getInterview() {
        return interviewRepository.findByDeletedFalse();
    }

    @Override
    public Interview getInterview(String id) {
        return interviewRepository.findByIdAndDeletedFalse(id);
//        Optional<Interview> findById = interviewRepository.findById(id);
//
//        if (findById.isPresent()) {
//            Interview interview = findById.get();
//            return interview;
//        }
//        return null;
    }


    @Override
    public Interview updateInterview(Interview interview) {
        if(interview==null)return null;
        Interview interview1 = interviewRepository.findByIdAndDeletedFalse(interview.getId());
        if(interview1 != null){
            return interviewRepository.save(interview);
        }
        return null;
    }


    @Override
    public long getInterviewSequenceNo() {

        final long increaseBy = 1;

        Query query = new Query(Criteria.where("interviewSeqName").is(Constants.interviewSeqName));
        Update update = new Update().inc("interviewSeqNum", increaseBy);

        FindAndModifyOptions options  = new FindAndModifyOptions();
        options.returnNew(true);
        options.upsert(true);

        SequenceGenerator count = mongoOperations.findAndModify(query, update, options, SequenceGenerator.class);

        return !Objects.isNull(count)? count.getInterviewSeqNum(): increaseBy;

    }
//    @Override
//    public List<Interview> findByReqId(String requirementId){
//        Criteria criteria1 = Criteria.where("requirementId").regex(requirementId);
//        Criteria criteria2 = Criteria.where("deleted").is(false);
//        Criteria criteria = new Criteria().andOperator(criteria1, criteria2);
//        Query query = new Query(criteria);
//
//        List<Interview> interviews = mongoTemplate.find(query, Interview.class);
//        return interviews;
//    }

}
