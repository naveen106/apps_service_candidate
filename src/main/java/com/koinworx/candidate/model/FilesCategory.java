package com.koinworx.candidate.model;

import com.koinworx.candidate.helper.DropDown;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "files_category")
public class FilesCategory {
    @Id
    private String id;
    private List<DropDown>category;
    private String fileId;
    private Boolean deleted = false;
}
