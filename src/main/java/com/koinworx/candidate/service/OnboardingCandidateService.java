package com.koinworx.candidate.service;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.OnboardingCandidate;

import java.util.List;

public interface OnboardingCandidateService {

    public OnboardingCandidate saveOnboardingCandidate(OnboardingCandidate onboardingCandidate);

    public OnboardingCandidate getOnboardingCandidateById(String id);
    public void updateOnboardingCandidate(OnboardingCandidate onboardingCandidate);

    public long getOnboardingCandidateSequenceNo();

}
