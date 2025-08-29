package com.aladdin.coursems.service.abstraction;

import com.aladdin.coursems.dao.domain.CourseEntity;
import com.aladdin.coursems.model.dto.CourseRequest;
import com.aladdin.coursems.model.dto.CourseResponse;
import com.aladdin.coursems.model.dto.CustomPage;
import com.aladdin.coursems.model.dto.CustomPageRequest;

public interface CourseService {

    CourseResponse save(CourseRequest dto);

    CourseResponse update(String id, CourseRequest dto);

    void assignInstructorToCourse(String courseId,Long instructorId);

    CustomPage<CourseResponse> findAll(CustomPageRequest pageRequest);

    CourseResponse findById(String id);

    void delete(String id);

    CourseEntity fetchCourse(String id);

}
