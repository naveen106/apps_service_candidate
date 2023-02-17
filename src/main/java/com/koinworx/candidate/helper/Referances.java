package com.koinworx.candidate.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Referances {

    private String refCompany;
    private String refName;
    private String email;
    private Long refPhone;
    private String refDesignation;
    private Integer createdBy;
    private LocalDate updatedDate;
    private Integer updatedBy;
    private Boolean deleted = false;
}
