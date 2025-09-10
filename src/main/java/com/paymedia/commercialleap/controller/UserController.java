package com.paymedia.commercialleap.controller;

import com.paymedia.commercialleap.dto.UserCreateRequest;
import com.paymedia.commercialleap.dto.UserResponse;
import com.paymedia.commercialleap.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody UserCreateRequest createRequest) {
        UserResponse createdUser = userService.createUser(createRequest);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

}
