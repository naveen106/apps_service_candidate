package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.ID_Generator;
import com.koinworx.candidate.repository.ID_GeneratorRepository;
import com.koinworx.candidate.service.Id_GeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AssignableTypeFilter;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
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
  
  @GetMapping("/list")
  public List<ID_Generator> getAll(){
    return id_generatorRepository.findByDeletedFalse();
  }
  
  @GetMapping("/candidate/getFieldNames")
  public HashSet<String> getAllFieldNames() {
    
    ClassPathScanningCandidateComponentProvider provider = new ClassPathScanningCandidateComponentProvider(false);
    provider.addIncludeFilter(new AssignableTypeFilter(Object.class));
    
    Set<BeanDefinition> components = provider.findCandidateComponents(Constants.modelPackageFullyQualifiedName);
    HashSet<String> classNames = new HashSet<>();
    
    for(BeanDefinition component : components) {
      String className = Objects.requireNonNull(component.getBeanClassName()).substring(component.getBeanClassName().lastIndexOf(".") + 1);
      //dollar sign in class name represents that there is an inner class on the right side of $ sign.
      if(!className.contains("$"))
        classNames.add(className);
    }
    return classNames;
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
