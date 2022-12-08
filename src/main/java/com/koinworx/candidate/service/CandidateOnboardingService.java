package com.koinworx.candidate.service;

import com.koinworx.candidate.model.CandidateOnboarding;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;

public interface CandidateOnboardingService {
  CandidateOnboarding save(CandidateOnboarding co, boolean submit);
  boolean alreadyExists(CandidateOnboarding co);
  
  void addDocuments(CandidateOnboarding co, ArrayList<MultipartFile> files)throws IOException;
}
