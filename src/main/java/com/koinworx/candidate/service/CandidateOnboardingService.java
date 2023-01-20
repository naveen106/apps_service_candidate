package com.koinworx.candidate.service;

import com.koinworx.candidate.model.CandidateOnboarding;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public interface CandidateOnboardingService {
  CandidateOnboarding save(CandidateOnboarding co, boolean submit);
  boolean alreadyExists(CandidateOnboarding co);
  
  void addDocuments(CandidateOnboarding co, ArrayList<MultipartFile> files)throws IOException;
  
  List<CandidateOnboarding> getAll();
  
  CandidateOnboarding getById(String id);
  
  CandidateOnboarding getByCandidateId(String id);
}
