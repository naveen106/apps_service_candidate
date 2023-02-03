package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.*;
import com.koinworx.candidate.repository.OnboardingCandidateRepository;
import com.koinworx.candidate.service.GenericModuleRestClient;
import com.koinworx.candidate.service.Id_GeneratorService;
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
    
//        @Autowired
//        static GenericModuleRestClient  genericModuleRestClient;
        private static void setDropdowns(OnboardingCandidate onboardingCandidate, Map<String,DropDown>dropDownMap){
            if(dropDownMap==null || onboardingCandidate == null)return;
            
            final String onboardingStatusId = onboardingCandidate.getOnboardingStatus()==null ? null : onboardingCandidate.getOnboardingStatus().getId();
            final String emailSentId = onboardingCandidate.getOnboardingEmailSent()==null ? null : onboardingCandidate.getOnboardingEmailSent().getId();
            final String offerLetterStatusId = onboardingCandidate.getOfferLetterStatus()==null ? null : onboardingCandidate.getOfferLetterStatus().getId();
            final String travelDateConfirmedId = onboardingCandidate.getTravelDateConfirmed()==null ? null : onboardingCandidate.getTravelDateConfirmed().getId();
            final String visaApprovedId = onboardingCandidate.getVisaApplicationApproved()==null ? null : onboardingCandidate.getVisaApplicationApproved().getId();
            final String visaApplicationSentId = onboardingCandidate.getVisaApplicationSent()==null ? null : onboardingCandidate.getVisaApplicationSent().getId();
            final String joinedId = onboardingCandidate.getJoined()== null ? null:onboardingCandidate.getJoined().getId();
            final String visaStampingDoneId = onboardingCandidate.getVisaStampingDone()==null ? null : onboardingCandidate.getVisaStampingDone().getId();
        
            onboardingCandidate.setOnboardingStatus(dropDownMap.get(onboardingStatusId));
            onboardingCandidate.setOnboardingEmailSent(dropDownMap.get(emailSentId));
            onboardingCandidate.setOfferLetterStatus(dropDownMap.get(offerLetterStatusId));
            onboardingCandidate.setTravelDateConfirmed(dropDownMap.get(travelDateConfirmedId));
            onboardingCandidate.setVisaApplicationApproved(dropDownMap.get(visaApprovedId));
            onboardingCandidate.setVisaApplicationSent(dropDownMap.get(visaApplicationSentId));
            onboardingCandidate.setJoined(dropDownMap.get(joinedId));
            onboardingCandidate.setVisaStampingDone(dropDownMap.get(visaStampingDoneId));
        }
        
        private static Map<String, DropDown> createDropdownMap(List<DropDown> dropdownList){
            Map<String, DropDown> dropDownMap = dropdownList.parallelStream()
                .collect(Collectors.toMap(DropDown::getId,Function.identity(),(v1,v2)->v1));
            return dropDownMap;
        }
    }

    @Autowired
    GenericModuleRestClient  genericModuleRestClient;
    
    @Autowired
    private OnboardingCandidateRepository onboardingCandidateRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    Id_GeneratorService id_generatorService;
    @Override
    public OnboardingCandidate saveOnboardingCandidate(OnboardingCandidate onboardingCandidate){
//        long lastSeqNumber = getOnboardingCandidateSequenceNo();
//        String id =  Constants.onboardingCandidateSeqName + lastSeqNumber;  //prefix + sequenceNumber
//        onboardingCandidate.setId(id);
//        return onboardingCandidateRepository.save(onboardingCandidate);
        
        final String fieldName = onboardingCandidate.getClass().getSimpleName();
        ID_Generator id_generator = id_generatorService.findByFieldName(fieldName);
    
        //if id_generator exist for onboardingCandidate in db.
        if(id_generator != null){
            final String finalId = id_generator.getIdPrefix() + id_generatorService.getCurrentNumber(onboardingCandidate);
            onboardingCandidate.setId(finalId);
            return onboardingCandidateRepository.save(onboardingCandidate);
        }
        return null;
    }

    @Override
    public OnboardingCandidate getOnboardingCandidateById(String id){
         OnboardingCandidate onboardingCandidate = onboardingCandidateRepository.findByIdAndDeletedFalse(id);
         List<DropDown> dropdownList = genericModuleRestClient.getDropdownList();
         
         if(onboardingCandidate==null || dropdownList==null) return null;
         
         Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap(dropdownList);
         InnerMethods.setDropdowns(onboardingCandidate, dropdownMap);
        
        return onboardingCandidate;
    }

    @Override
    public List<OnboardingCandidate> getOnboardingCandidate() {
        List<OnboardingCandidate> onboardingCandidates = onboardingCandidateRepository.findByDeletedFalse();
        List<DropDown> dropdownList = genericModuleRestClient.getDropdownList();
        
        if(onboardingCandidates == null || dropdownList == null) return null;
        
        Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap(dropdownList);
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
        List<DropDown> dropdownList = genericModuleRestClient.getDropdownList();
    
        if(dropdownList == null) return null;
    
        Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap(dropdownList);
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
            List<DropDown> dropdownList = genericModuleRestClient.getDropdownList();
    
            if(dropdownList == null) return null;
    
            Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap(dropdownList);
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
        List<DropDown> dropdownList = genericModuleRestClient.getDropdownList();
    
        if(dropdownList == null) return null;
    
        Map<String, DropDown> dropdownMap = InnerMethods.createDropdownMap(dropdownList);
        
        onboardingCandidates.parallelStream().forEach(OC -> InnerMethods.setDropdowns(OC,dropdownMap));
        return onboardingCandidates;
    }
    @Override
    public long getOnboardingCandidateSequenceNo() {

        final long increaseBy = 1;

        Query query = new Query(Criteria.where("onboardingCandidateSeqName").is(Constants.onboardingCandidateSeqName));
        Update update = new Update().inc("onboardingCandidateSeqNum", increaseBy);

        FindAndModifyOptions options  = new FindAndModifyOptions();
        options.returnNew(true);
        options.upsert(true);

        SequenceGenerator count = mongoTemplate.findAndModify(query, update, options, SequenceGenerator.class);

        return !Objects.isNull(count)? count.getOnboardingCandidateSeqNum(): increaseBy;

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
