package com.aladdin.coursems.dao.repository;

import com.aladdin.coursems.dao.domain.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<CourseEntity,String> {
}
