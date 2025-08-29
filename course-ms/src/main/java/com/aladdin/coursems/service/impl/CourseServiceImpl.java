package com.aladdin.coursems.service.impl;

import com.aladdin.coursems.client.UserClient;
import com.aladdin.coursems.dao.domain.CourseEntity;
import com.aladdin.coursems.dao.repository.CourseRepository;
import com.aladdin.coursems.exception.NotFoundException;
import com.aladdin.coursems.mapper.CourseMapper;
import com.aladdin.coursems.model.dto.CourseRequest;
import com.aladdin.coursems.model.dto.CourseResponse;
import com.aladdin.coursems.model.dto.CustomPage;
import com.aladdin.coursems.model.dto.CustomPageRequest;
import com.aladdin.coursems.service.abstraction.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.HashSet;

import static com.aladdin.coursems.mapper.PageMapper.PAGE_MAPPER;
import static com.aladdin.coursems.model.enums.ErrorConstants.COURSE_NOT_FOUND;
import static com.aladdin.coursems.util.IDGenerator.normalizeString;

@Slf4j
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseMapper courseMapper;
    private final CourseRepository courseRepository;
    private final UserClient userClient;

    @Override
    public CourseResponse save(CourseRequest dto) {
        log.info("ActionLog.save().STARTED");
        var entity = courseMapper.toEntity(dto);
        entity.setId(normalizeString(dto.getName()));
        var response = courseMapper.toResponse(courseRepository.save(entity));
        log.info("ActionLog.save().SUCCESS");
        return response;
    }


    @Override
    public CourseResponse update(String id, CourseRequest dto) {
        log.info("ActionLog.update().STARTED");
        var course = fetchCourse(id);
        courseMapper.updateEntity(course, dto);
        var savedCourse = courseRepository.save(course);
        var response = courseMapper.toResponse(savedCourse);
        log.info("ActionLog.update().SUCCESS");
        return response;
    }

    @Override
    public void assignInstructorToCourse(String courseId, Long instructorId) {
        log.info("ActionLog.assignInstructorToCourse().STARTED");
        var course = fetchCourse(courseId);
        var userResponse = userClient.getUser(instructorId);
        if (CollectionUtils.isEmpty(course.getInstructors())) {
            course.setInstructors(new HashSet<>());
        }
        course.getInstructors().add(userResponse.getId());
        courseRepository.save(course);
        log.info("ActionLog.assignInstructorToCourse().SUCCESS");
    }

    @Override
    public CustomPage<CourseResponse> findAll(CustomPageRequest pageRequest) {
        log.info("ActionLog.findAll().STARTED");
        var pageable = PageRequest.of(pageRequest.getPage(), pageRequest.getSize());
        var courses = courseRepository.findAll(pageable);
        var courseResponse = PAGE_MAPPER.toCustomPage(courses, courseMapper::toResponse);
        log.info("ActionLog.findAll().SUCCESS");
        return courseResponse;
    }

    @Override
    public CourseResponse findById(String id) {
        log.info("ActionLog.findById().STARTED");
        var course = fetchCourse(id);
        var response = courseMapper.toResponse(course);
        log.info("ActionLog.findById().SUCCESS");
        return response;
    }

    @Override
    public void delete(String id) {
        log.info("ActionLog.delete().STARTED");
        var course = fetchCourse(id);
        course.setDeleted(true);
        courseRepository.save(course);
        log.info("ActionLog.delete().SUCCESS");
    }

    @Override
    public CourseEntity fetchCourse(String id) {
        log.info("ActionLog.fetchCourse().STARTED");
        var course = courseRepository.findById(id).orElseThrow(() -> new NotFoundException(COURSE_NOT_FOUND.getMessage().formatted(id),
                COURSE_NOT_FOUND.getCode()));
        log.info("ActionLog.fetchCourse().SUCCESS");
        return course;
    }
}
