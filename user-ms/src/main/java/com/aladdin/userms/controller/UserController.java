package com.aladdin.userms.controller;

import com.aladdin.userms.model.dto.UserRequest;
import com.aladdin.userms.model.dto.UserResponse;
import com.aladdin.userms.model.dto.CustomPage;
import com.aladdin.userms.model.dto.CustomPageRequest;
import com.aladdin.userms.service.abstraction.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 201
    public void create(@RequestBody UserRequest request) {
        userService.save(request);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody UserRequest request) {
        userService.update(id, request);
    }

    @GetMapping
    public CustomPage<UserResponse> findAll(@RequestBody CustomPageRequest pageRequest) {
        return userService.findAll(pageRequest);
    }

    @GetMapping("/{id}")
    public UserResponse findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @GetMapping("/internal/{id}")
    public UserResponse getUserInternal(@PathVariable Long id) {
        return userService.findById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
