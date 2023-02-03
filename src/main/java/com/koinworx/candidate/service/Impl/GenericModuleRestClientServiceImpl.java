package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.DropDown;
import com.koinworx.candidate.service.GenericModuleRestClient;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
@Service
public class GenericModuleRestClientServiceImpl implements GenericModuleRestClient {
   private final String baseUrl = "http://koinworxGeneric:8080/dropdown";

    private final WebClient webClient = WebClient.create(baseUrl);
    @Override
    public List<DropDown> getDropdownList() {
        return webClient.get()
                .uri("/list")
                .retrieve()
                .bodyToFlux(DropDown.class)
                .collectList().block();
    }
}
