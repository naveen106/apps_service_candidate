package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DropDown {
    private String id;
    private String code;
    private String value;
//    private String createdDate;
//    private Integer createdBy;
//    private Date updatedDate;
//    private Integer updatedBy;
//    private Boolean deleted;
}
