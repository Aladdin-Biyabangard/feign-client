package com.aladdin.coursems.mapper;


import com.aladdin.coursems.dao.domain.CourseEntity;
import com.aladdin.coursems.model.dto.CourseRequest;
import com.aladdin.coursems.model.dto.CourseResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseEntity toEntity(CourseRequest dto);


    CourseResponse toResponse(CourseEntity entity);

    void updateEntity(@MappingTarget CourseEntity entity, CourseRequest dto);

}
