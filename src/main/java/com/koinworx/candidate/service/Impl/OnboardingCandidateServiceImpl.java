package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.OnboardingCandidate;
import com.koinworx.candidate.repository.OnboardingCandidateRepository;
import com.koinworx.candidate.service.OnboardingCandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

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
        return onboardingCandidateRepository.save(onboardingCandidate);
    }

    @Override
    public OnboardingCandidate getOnboardingCandidateById(String id){
        Optional<OnboardingCandidate> findById = onboardingCandidateRepository.findById(id);


        if (findById.isPresent()) {
            OnboardingCandidate onboardingCandidateEntity = findById.get();
            return onboardingCandidateEntity;
        }
        return null;
    }
    @Override
    public void updateOnboardingCandidate(OnboardingCandidate onboardingCandidate)
    {

    }
}
