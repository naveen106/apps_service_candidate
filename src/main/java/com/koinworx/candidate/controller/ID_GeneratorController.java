package com.koinworx.candidate.controller;

import com.koinworx.candidate.config.Constants;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AssignableTypeFilter;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:3002", "http://localhost:3003"})
@RestController
@RequestMapping("/candidate/idSequence")
public class ID_GeneratorController {

  @GetMapping("/getFieldNames")
  public Set<String> getAllFieldNames() {
      ClassPathScanningCandidateComponentProvider provider = new ClassPathScanningCandidateComponentProvider(false);
      provider.addIncludeFilter(new AssignableTypeFilter(Object.class));
    
      Set<BeanDefinition> components = provider.findCandidateComponents(Constants.modelPackageFullyQualifiedName);
      HashSet<String> classNames = new HashSet<>();
    
      for(BeanDefinition component : components) {
        String fullyQualifiedClassName = component.getBeanClassName();
        String className = Objects.requireNonNull(fullyQualifiedClassName).substring(fullyQualifiedClassName.lastIndexOf(".") + 1);
        //dollar sign in class name represents that there is an inner class on the right side of $ sign.
        if(!className.contains("$"))
          classNames.add(className);
      }
      return classNames;
  }
}
