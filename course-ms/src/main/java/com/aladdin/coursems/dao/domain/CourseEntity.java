package com.aladdin.coursems.dao.domain;

import com.aladdin.coursems.model.enums.CategoryType;
import com.aladdin.coursems.model.enums.CourseFormat;
import com.aladdin.coursems.model.enums.CourseLevel;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static jakarta.persistence.FetchType.EAGER;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Getter
@Setter
@Table(name = "courses", indexes = {
        @Index(name = "idx_course_name", columnList = "name")
})
public class CourseEntity {

    @Id
    private String id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;


    @Column(nullable = false, columnDefinition = "TEXT")
    private String icon;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CourseLevel level;

    @ElementCollection(fetch = EAGER)
    @CollectionTable(name = "course_tags", joinColumns = @JoinColumn(name = "course_id"))
    @Column(name = "tag")
    private Set<String> tags = new HashSet<>();

    @Enumerated(EnumType.STRING)
    private CategoryType categoryType;

    @Enumerated(EnumType.STRING)
    @Column(name = "course_format")
    private CourseFormat courseFormat = CourseFormat.IN_CLASS;

    @ElementCollection(fetch = EAGER)
    @CollectionTable(name = "course_instructors", joinColumns = @JoinColumn(name = "course_id"))
    @Column(name = "instructors")
    private Set<Long> instructors = new HashSet<>();

    private boolean deleted = false;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}