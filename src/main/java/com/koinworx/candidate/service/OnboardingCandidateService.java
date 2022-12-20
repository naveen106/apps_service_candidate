package com.koinworx.candidate.service;

import com.koinworx.candidate.model.OnboardingCandidate;

public interface OnboardingCandidateService {

    public OnboardingCandidate saveOnboardingCandidate(OnboardingCandidate onboardingCandidate);

    public OnboardingCandidate getOnboardingCandidateById(String id);

    public long getOnboardingCandidateSequenceNo();

    public void updateOnboardingCandidate(OnboardingCandidate onboardingCandidate);

    public void deleteOnboardingCandidate(OnboardingCandidate onboardingCandidate);


}
