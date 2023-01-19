package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.DropDown;
import com.koinworx.candidate.model.OnboardingCandidate;
import com.koinworx.candidate.model.SequenceGenerator;
import com.koinworx.candidate.repository.OnboardingCandidateRepository;
import com.koinworx.candidate.service.GenericModuleRestClient;
import com.koinworx.candidate.service.OnboardingCandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class OnboardingCandidateServiceImpl implements OnboardingCandidateService {

    private static class InnerMethods{
        
        private static void setDropdowns(OnboardingCandidate onboardingCandidate, Map<String,DropDown>dropDownMap){
    
            //IDs of dropdown
            final String onboardingStatusId = onboardingCandidate.getOnboardingStatus().getId();
            final String emailSentId = onboardingCandidate.getOnboardingEmailSent().getId();
            final String offerLetterStatusId = onboardingCandidate.getOfferLetterStatus().getId();
            final String travelDateConfirmedId = onboardingCandidate.getTravelDateConfirmed().getId();
            final String visaApprovedId = onboardingCandidate.getVisaApplicationApproved().getId();
            final String visaApplicationSentId = onboardingCandidate.getVisaApplicationSent().getId();
            final String joinedId = onboardingCandidate.getJoined().getId();
            final String visaStampingDoneId = onboardingCandidate.getVisaStampingDone().getId();
    
            onboardingCandidate.setOnboardingStatus(dropDownMap.get(onboardingStatusId));
            onboardingCandidate.setOnboardingEmailSent(dropDownMap.get(emailSentId));
            onboardingCandidate.setOfferLetterStatus(dropDownMap.get(offerLetterStatusId));
            onboardingCandidate.setTravelDateConfirmed(dropDownMap.get(travelDateConfirmedId));
            onboardingCandidate.setVisaApplicationApproved(dropDownMap.get(visaApprovedId));
            onboardingCandidate.setVisaApplicationSent(dropDownMap.get(visaApplicationSentId));
            onboardingCandidate.setJoined(dropDownMap.get(joinedId));
            onboardingCandidate.setVisaStampingDone(dropDownMap.get(visaStampingDoneId));
        }
        
        private static Map<String, DropDown> createDropdownMap(){
    
            List<DropDown> dropdownList = genericModuleRestClient.getDropdownList();
    
            Map<String, DropDown> dropDownMap = dropdownList.parallelStream()
                .collect(Collectors.toMap(DropDown::getId,Function.identity(),(v1,v2)->v1));
            
            return dropDownMap;
        }
    }

    @Autowired
    static GenericModuleRestClient  genericModuleRestClient;
    
    @Autowired
    private OnboardingCandidateRepository onboardingCandidateRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Override
    public OnboardingCandidate saveOnboardingCandidate(OnboardingCandidate onboardingCandidate){
        long lastSeqNumber = getOnboardingCandidateSequenceNo();
        String id =  Constants.candidateOnboardingSeqName + lastSeqNumber;  //prefix + sequenceNumber
        onboardingCandidate.setId(id);
        return onboardingCandidateRepository.save(onboardingCandidate);
    }

    @Override
    public OnboardingCandidate getOnboardingCandidateById(String id){
         OnboardingCandidate onboardingCandidate = onboardingCandidateRepository.findByIdAndDeletedFalse(id);
         if(onboardingCandidate==null) return null;
         Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap();
         InnerMethods.setDropdowns(onboardingCandidate, dropdownMap);
        
        return onboardingCandidate;
    }

    @Override
    public List<OnboardingCandidate> getOnboardingCandidate() {
        List<OnboardingCandidate> onboardingCandidates = onboardingCandidateRepository.findByDeletedFalse();
        Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap();
        onboardingCandidates.parallelStream().forEach(OC -> InnerMethods.setDropdowns(OC,dropdownMap));
        return onboardingCandidates;
        
    }
    @Override
    public List<OnboardingCandidate> getOnboardingCandidateByRequirementId(String requirementId) {
        Criteria criteria1 = Criteria.where("requirementId").regex(requirementId);
        Criteria criteria2 = Criteria.where("deleted").is(false);
        Criteria criteria = new Criteria().andOperator(criteria1, criteria2);
        Query query = new Query(criteria);
       
        List<OnboardingCandidate> onboardingCandidates = mongoTemplate.find(query, OnboardingCandidate.class);
        Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap();
        onboardingCandidates.parallelStream().forEach(OC -> InnerMethods.setDropdowns(OC,dropdownMap));
        return onboardingCandidates;
    }


        @Override
    public List<OnboardingCandidate> getOnboardingCandidateByCandidateId(String candidateId){
            Criteria criteria1 = Criteria.where("candidateId").regex(candidateId);
            Criteria criteria2 = Criteria.where("deleted").is(false);
            Criteria criteria = new Criteria().andOperator(criteria1, criteria2);
            Query query = new Query(criteria);
            
            List<OnboardingCandidate> onboardingCandidates = mongoTemplate.find(query, OnboardingCandidate.class);
            Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap();
            onboardingCandidates.parallelStream().forEach(OC -> InnerMethods.setDropdowns(OC,dropdownMap));
            return onboardingCandidates;
        }


    @Override
    public List<OnboardingCandidate> getOnboardingCandidateFirstName(String firstName, String requirementId){
        Criteria criteria1 = Criteria.where("firstName").regex(firstName);
        Criteria criteria2 = Criteria.where("requirementId").is(requirementId);
        Criteria criteria3 = Criteria.where("deleted").is(false);
        Criteria criteria = new Criteria().andOperator(criteria1,criteria2,criteria3);
        Query query = new Query(criteria);
    
        List<OnboardingCandidate> onboardingCandidates = mongoTemplate.find(query, OnboardingCandidate.class);
        Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap();
        onboardingCandidates.parallelStream().forEach(OC -> InnerMethods.setDropdowns(OC,dropdownMap));
        return onboardingCandidates;
    }
    
    @Override
    public List<OnboardingCandidate> getCandidatesWithBGC_Completed(String fullName) {
        
        Criteria criteria1 = Criteria.where("firstName").regex(fullName);
        Criteria criteria2 = Criteria.where("lastName").regex(fullName);
        Criteria CRITERIA_1 = criteria1.orOperator(criteria2);
        Criteria CRITERIA_2 = Criteria.where("BGC").is("completed");
        
        Criteria criteria = new Criteria().andOperator(CRITERIA_1,CRITERIA_2);
        
        Query query = new Query(criteria1.orOperator(criteria2));
    
        List<OnboardingCandidate> onboardingCandidates = mongoTemplate.find(query, OnboardingCandidate.class);
        Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap();
        onboardingCandidates.parallelStream().forEach(OC -> InnerMethods.setDropdowns(OC,dropdownMap));
        return onboardingCandidates;
    }
    
    @Override
    public long getOnboardingCandidateSequenceNo() {

        final long increaseBy = 1;

        Query query = new Query(Criteria.where("candidateOnboardingSeqName").is(Constants.candidateOnboardingSeqName));
        Update update = new Update().inc("candidateOnboardingSeqNum", increaseBy);

        FindAndModifyOptions options  = new FindAndModifyOptions();
        options.returnNew(true);
        options.upsert(true);

        SequenceGenerator count = mongoTemplate.findAndModify(query, update, options, SequenceGenerator.class);

        return !Objects.isNull(count)? count.getCandidateOnboardingSeqNum() : increaseBy;

    }

    @Override
    public void updateOnboardingCandidate(OnboardingCandidate onboardingCandidate) {
        Query query = new Query(Criteria.where("id").is(onboardingCandidate.getId()));
        OnboardingCandidate dbOnboardingCandidate = mongoTemplate.findOne(query, OnboardingCandidate.class);

        if (dbOnboardingCandidate!= null) {
            onboardingCandidateRepository.save(onboardingCandidate);
        }
    }

    @DeleteMapping("/remove")
    @ResponseBody
    public void deleteOnboardingCandidate(OnboardingCandidate onboardingCandidate) {
        Query query = new Query(Criteria.where("id").is(onboardingCandidate.getId()));
        OnboardingCandidate dbOnboardingCandidate = mongoTemplate.findOne(query, OnboardingCandidate.class);

        if (dbOnboardingCandidate!= null) {
            dbOnboardingCandidate.setDeleted(true);
            onboardingCandidateRepository.save(dbOnboardingCandidate);
        }
    }

    @Override
    public String getCurrentDate() {
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        Date date = new Date();
        return formatter.format(date);
    }

}
