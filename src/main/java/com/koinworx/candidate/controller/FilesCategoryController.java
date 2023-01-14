package com.koinworx.candidate.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.DropDown;
import com.koinworx.candidate.model.FilesCategory;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.service.CandidateService;
import com.koinworx.candidate.service.FileService;
import com.koinworx.candidate.service.FilesCategoryService;
import com.koinworx.candidate.service.GenericModuleRestClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.unbrokendome.jackson.beanvalidation.BeanValidationModule;

import javax.validation.Validation;
import javax.validation.ValidatorFactory;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/files_category")
public class FilesCategoryController {

    @Autowired
    private FilesCategoryService filesCategoryService;

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private FileService fileService;

    @Autowired
    private MongoTemplate mongoTemplate;


    @Autowired
    private GenericModuleRestClient restClient;

    @PostMapping("/add")
    public FilesCategory saveCandidate(@RequestParam("filesObjCategory") String filesObjCategory, @RequestParam("file") MultipartFile file) throws IOException {
        ValidatorFactory factory = Validation.byDefaultProvider().configure().buildValidatorFactory();
        BeanValidationModule module = new BeanValidationModule(factory);
        ObjectMapper mapper = new ObjectMapper().registerModule(module);
        FilesCategory filesCategoryEntity = mapper.readValue(filesObjCategory, FilesCategory.class);
        String fileId = fileService.addFile(file);
        filesCategoryEntity.setFileId(fileId);
        return filesCategoryService.saveFileCategory(filesCategoryEntity);
    }

    @GetMapping("/list")
    public List<FilesCategory> getFilesCategory() {
        List<DropDown> dropdownList=restClient.getDropdownList();


        Map<String, DropDown> dropdownMap = dropdownList.stream()
                .collect(Collectors.toMap(DropDown::getId, Function.identity(), (v1, v2) -> v1));

        List<FilesCategory> filesCategoryList=filesCategoryService.getAllFileCategory();

       for(FilesCategory filesCategory : filesCategoryList){
            List<DropDown> categoryList = filesCategory.getCategory();
            if(categoryList != null) {

                List<DropDown> fileCategories = categoryList.stream().map(
                                filesCategory1 -> dropdownMap.get(filesCategory1.getId()))
                        .collect(Collectors.toList());

                filesCategory.setCategory(fileCategories);

            }


        }

        return filesCategoryList;
    }


    @GetMapping("/{id}")
    public FilesCategory getFilesCategoryById(@PathVariable("id") String id) {

        List<DropDown> dropdownList=restClient.getDropdownList();
        FilesCategory filesCategory=filesCategoryService.getFileCategoryById(id);


        Map<String, DropDown> dropdownMap = dropdownList.stream()
                .collect(Collectors.toMap(DropDown::getId, Function.identity(), (v1, v2) -> v1));

        List<DropDown> categoryList = filesCategory.getCategory();
        List<DropDown> fileCategories = categoryList.stream().map(
                        filesCategory1->dropdownMap.get(filesCategory1.getId()))
                .collect(Collectors.toList());

        filesCategory.setCategory(fileCategories);

        return filesCategory;
    }




}
