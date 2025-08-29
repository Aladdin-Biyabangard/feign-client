package com.aladdin.coursems.model.enums;

import lombok.Getter;

@Getter
public enum ErrorConstants {

    COURSE_NOT_FOUND("COURSE_NOT_FOUND", "Course not found with id: %s"),
    USER_NOT_FOUND("USER_NOT_FOUND", "User not found with id: %s");

    private final String code;
    private final String message;

    ErrorConstants(String code, String message) {
        this.code = code;
        this.message = message;
    }
}