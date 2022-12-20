package com.koinworx.candidate.service;

import com.koinworx.candidate.model.OnboardingCandidate;

public interface OnboardingCandidateService {

    public OnboardingCandidate saveOnboardingCandidate(OnboardingCandidate onboardingCandidate);

    public OnboardingCandidate getOnboardingCandidateById(String id);
    public void updateOnboardingCandidate(OnboardingCandidate onboardingCandidate);


}
