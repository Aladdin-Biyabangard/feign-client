package com.aladdin.coursems.model.dto;

import com.aladdin.coursems.model.enums.CategoryType;
import com.aladdin.coursems.model.enums.CourseFormat;
import com.aladdin.coursems.model.enums.CourseLevel;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;


@AllArgsConstructor
@Data
public class CourseResponse {

    private String id;

    private String name;

    private String description;

    private String icon;

    private CourseLevel level;

    private Set<String> tags;

    private CategoryType categoryType;

    private CourseFormat courseFormat;

    private Set<String> instructors;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
