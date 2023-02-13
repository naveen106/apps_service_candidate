package com.koinworx.candidate.service;

import com.koinworx.candidate.model.DropDown;

import java.util.List;

public interface GenericModuleRestClient {
    List<DropDown> getDropdownList();
    String generateId(String fieldName);
  List<String> getModelPackageClassesList();
}
