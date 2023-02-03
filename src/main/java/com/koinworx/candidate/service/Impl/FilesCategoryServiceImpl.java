package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.FilesCategory;
import com.koinworx.candidate.model.ID_Generator;
import com.koinworx.candidate.model.SequenceGenerator;
import com.koinworx.candidate.repository.FilesCategoryRepository;
import com.koinworx.candidate.service.FilesCategoryService;
import com.koinworx.candidate.service.Id_GeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class FilesCategoryServiceImpl implements FilesCategoryService {

    @Autowired
    private FilesCategoryRepository filesCategoryRepository;


    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private MongoOperations mongoOperations;

    @Autowired
    Id_GeneratorService id_generatorService;
    @Override
    public FilesCategory saveFileCategory(FilesCategory filesCategory){
//        long lastSeqNumber = getFileCategorySequenceNo();
//        String id =  Constants.fileCategorySeqName+lastSeqNumber;  //prefix + sequenceNumber
//        filesCategory.setId(id);
//        return filesCategoryRepository.save(filesCategory);
        
        final String fieldName = filesCategory.getClass().getSimpleName();
        ID_Generator id_generator = id_generatorService.findByFieldName(fieldName);
    
        //if id_generator exist for Candidate in db.
        if(id_generator != null){
            final String finalId = id_generator.getIdPrefix() + id_generatorService.getCurrentNumber(filesCategory);
            filesCategory.setId(finalId);
            return filesCategoryRepository.save(filesCategory);
        }
        return null;
    }

    @Override
    public List<FilesCategory> getAllFileCategory() {
        return mongoTemplate.findAll(FilesCategory.class);

    }

    @Override
    public FilesCategory getFileCategoryById(String id){
        Optional<FilesCategory> findById = filesCategoryRepository.findById(id);


        if (findById.isPresent()) {
            FilesCategory filesCategoryEntity = findById.get();
            if (filesCategoryEntity.getDeleted()==false)
                return filesCategoryEntity;
        }
        return null;
    }

    @Override
    public long getFileCategorySequenceNo() {

        final long increaseBy = 1;

        Query query = new Query(Criteria.where("fileCategorySeqName").is(Constants.fileCategorySeqName));
        Update update = new Update().inc("fileCategorySeqNum", increaseBy);

        FindAndModifyOptions options  = new FindAndModifyOptions();
        options.returnNew(true);
        options.upsert(true);

        SequenceGenerator count = mongoOperations.findAndModify(query, update, options, SequenceGenerator.class);

        return !Objects.isNull(count)? count.getFileCategorySeqNum() : increaseBy;

    }



}
