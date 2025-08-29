package com.aladdin.coursems.client;

import com.aladdin.coursems.model.client.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "user-ms",
        url = "http://localhost:8080")
public interface UserClient {

    @GetMapping(path ="internal/v1/users/{id}")
    UserResponse getUser(@PathVariable Long id);

}
