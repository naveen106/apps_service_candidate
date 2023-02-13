package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.helper.DropDown;
import com.koinworx.candidate.service.GenericModuleRestClient;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
@Service
public class GenericModuleRestClientServiceImpl implements GenericModuleRestClient {
    private final String baseUrl = "http://koinworxGeneric:8080";
    private final WebClient webClient = WebClient.create(baseUrl);
    @Override
    public List<DropDown> getDropdownList() {
        return webClient.get()
                .uri("/dropdown/list")
                .retrieve()
                .bodyToFlux(DropDown.class)
                .collectList().block();
    }

    @Override
    public String generateId(String fieldName){
        return webClient.get()
            .uri("/idSequence/generateId/{fieldName}",fieldName)
            .retrieve()
            .bodyToMono(String.class)
            .block();
    }
    @Override
    public String generateId(String fieldName) {
        return webClient.get()
                .uri("/idSequence/generateId/{fieldName}",fieldName)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
