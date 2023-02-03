package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.ID_Generator;
import com.koinworx.candidate.repository.ID_GeneratorRepository;
import com.koinworx.candidate.service.Id_GeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:3002", "http://localhost:3003"})
@RestController
@RequestMapping("/idSequence")
public class ID_GeneratorController {
  
  @Autowired
  ID_GeneratorRepository id_generatorRepository;
  
  @Autowired
  Id_GeneratorService id_generatorService;
  
  @GetMapping("/{id}")
  public ID_Generator getById(@PathVariable("id")String id){
    return id_generatorRepository.findByIdAndDeletedFalse(id);
  }
  
  @GetMapping("/fieldName/{fieldName}")
  public ID_Generator getByFieldName(@PathVariable("fieldName")String fieldName){
    return id_generatorRepository.findByFieldNameAndDeletedFalse(fieldName);
  }
  
  //to be called by webClient
  @ResponseBody
  @GetMapping("/generateId/{fieldName}")
  public String generatId(@PathVariable("fieldName")String fieldName){
    return id_generatorService.generateId(fieldName);
  }
  
  
  @GetMapping("/list")
  public List<ID_Generator> getAll(){
    return id_generatorRepository.findByDeletedFalse();
  }
  
  @GetMapping("/getFieldNames")
  public Set<String> getAllFieldNames() {
    return id_generatorService.getAllFieldNames();
  }
  @PostMapping("/add")
  public ID_Generator addIdGenerator(@RequestBody ID_Generator id_Generator) {
    return id_generatorService.addIdGenerator(id_Generator);
  }
  
  @PutMapping("/update")
  public ID_Generator updateIdGenerator(@RequestBody ID_Generator id_generator) {
    return id_generatorService.updateIdGenerator(id_generator);
  }
  
  @DeleteMapping("/remove/{id}")
  public void removeIdGenerator(@PathVariable("id")String id) {
    id_generatorService.deleteIdGenerator(id);
  }
  
}
