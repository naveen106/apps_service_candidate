package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.Interview;
import com.koinworx.candidate.model.SequenceGenerator;
import com.koinworx.candidate.repository.InterviewRepository;
import com.koinworx.candidate.service.Id_GeneratorService;
import com.koinworx.candidate.service.InterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
@Service
public class InterviewServiceImpl implements InterviewService {

    @Autowired
    private InterviewRepository interviewRepository;

    @Autowired
    Id_GeneratorService id_generatorService;
    
    @Autowired
    private MongoOperations mongoOperations;

    @Override
    public Interview saveInterview(Interview interview){
//        long lastSeqNumber = getInterviewSequenceNo();
//        String id =  Constants.interviewSeqName + lastSeqNumber;  //prefix + sequenceNumber
//        interview.setId(id);
        final String className = interview.getClass().getSimpleName();
        final String finalId = id_generatorService.generateId(className);
        if (finalId!=null) {
            interview.setId(finalId);
            return interviewRepository.insert(interview);
        }
        return null;
        
//        final String fieldName = interview.getClass().getSimpleName();
//        ID_Generator id_generator = id_generatorService.findByFieldName(fieldName);
//
//        if(id_generator==null)
//            return null;
//
//        final String finalId = id_generator.getIdPrefix()+id_generatorService.getCurrentNumber(interview);
//        interview.setId(finalId);
//        return interviewRepository.save(interview);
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
}
