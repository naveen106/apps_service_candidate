package com.koinworx.candidate.service;

import com.koinworx.candidate.model.FilesCategory;

import java.util.List;

public interface FilesCategoryService {

    public FilesCategory saveFileCategory(FilesCategory filesCategory);

    public List<FilesCategory> getAllFileCategory();

    public FilesCategory getFileCategoryById(String id);

    public long getFileCategorySequenceNo();
}
