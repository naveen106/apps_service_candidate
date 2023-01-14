package com.koinworx.candidate.repository;

import com.koinworx.candidate.model.FilesCategory;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FilesCategoryRepository extends MongoRepository<FilesCategory,String> {
}
