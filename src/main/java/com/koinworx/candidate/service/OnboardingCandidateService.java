package com.koinworx.candidate.service;

import com.koinworx.candidate.model.OnboardingCandidate;

import java.util.List;

public interface OnboardingCandidateService {

    public OnboardingCandidate saveOnboardingCandidate(OnboardingCandidate onboardingCandidate);

    public OnboardingCandidate getOnboardingCandidateById(String id);

    public long getOnboardingCandidateSequenceNo();

    public void updateOnboardingCandidate(OnboardingCandidate onboardingCandidate);

    public void deleteOnboardingCandidate(OnboardingCandidate onboardingCandidate);

    public List<OnboardingCandidate> getOnboardingCandidate();
    public List<OnboardingCandidate> getOnboardingCandidateByRequirementId(String requirementId);

    public List<OnboardingCandidate> getOnboardingCandidateByCandidateId(String candidateId);
    public String getCurrentDate();

    public List<OnboardingCandidate> getOnboardingCandidateFirstName(String firstName, String requirementId );
  
  
  List<OnboardingCandidate> getCandidatesWithBGC_Completed(String fullName);
}
