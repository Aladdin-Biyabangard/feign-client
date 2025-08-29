package com.aladdin.coursems.model.dto;

import com.aladdin.coursems.model.enums.CategoryType;
import com.aladdin.coursems.model.enums.CourseFormat;
import com.aladdin.coursems.model.enums.CourseLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CourseRequest {


    @NotBlank
    @Size(max = 200)
    private String name;

    @NotBlank
    private String description;

    private String icon;

    private CourseLevel level;

    private Set<String> tags;

    private CategoryType categoryType;

    private CourseFormat courseFormat;

}