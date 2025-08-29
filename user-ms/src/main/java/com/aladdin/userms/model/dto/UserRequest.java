package com.aladdin.userms.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UserRequest {

    private String firstName;

    private String lastName;

    private String password;

    private String email;
}
