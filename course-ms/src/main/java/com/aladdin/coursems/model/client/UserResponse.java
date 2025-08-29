package com.aladdin.coursems.model.client;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UserResponse {

    private Long id;
    private String userName;
    private String email;
}
