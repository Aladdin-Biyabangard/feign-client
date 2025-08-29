package com.aladdin.userms.model.enums;

import lombok.Getter;

@Getter
public enum ErrorConstants {

    USER_NOT_FOUND("USER_NOT_FOUND", "User not found with id: %s");

    private final String code;
    private final String message;

    ErrorConstants(String code, String message) {
        this.code = code;
        this.message = message;
    }
}