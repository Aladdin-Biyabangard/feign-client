package com.aladdin.coursems.controller;

import com.aladdin.coursems.model.dto.CourseRequest;
import com.aladdin.coursems.model.dto.CourseResponse;
import com.aladdin.coursems.model.dto.CustomPage;
import com.aladdin.coursems.model.dto.CustomPageRequest;
import com.aladdin.coursems.service.abstraction.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 201
    public CourseResponse create(@RequestBody CourseRequest request) {
        return courseService.save(request);
    }

    @PutMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public CourseResponse update(@PathVariable String id, @RequestBody CourseRequest request) {
        return courseService.update(id, request);
    }

    @PatchMapping("/{courseId}/instructors/{instructorId}")
    @ResponseStatus(NO_CONTENT)
    public void assignInstructorToCourse(@PathVariable String courseId,
                                         @PathVariable Long instructorId) {
        courseService.assignInstructorToCourse(courseId, instructorId);
    }

    @GetMapping
    public CustomPage<CourseResponse> findAll(@RequestBody CustomPageRequest pageRequest) {
        return courseService.findAll(pageRequest);
    }

    @GetMapping("/{id}")
    public CourseResponse findById(@PathVariable String id) {
        return courseService.findById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT) // 204
    public void delete(@PathVariable String id) {
        courseService.delete(id);
    }
}
