package com.koinworx.candidate.service;

import com.koinworx.candidate.helper.SuccessResponse;
import com.koinworx.candidate.model.CandidateOnboarding;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public interface CandidateOnboardingService {
  SuccessResponse<CandidateOnboarding> save(CandidateOnboarding co, boolean submit);
  boolean alreadyExists(CandidateOnboarding co);
  
  void addDocumentsAndIdentities(CandidateOnboarding co, ArrayList<MultipartFile> files, ArrayList<MultipartFile> identityFileList)throws IOException;
  
  List<CandidateOnboarding> getAll();
  
  CandidateOnboarding getById(String id);
  CandidateOnboarding getByCandidateId(String id);
  
  Map<String,Object> getDocByCandidateId(String id);
}
