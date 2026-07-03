package com.hospital.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.modal.AppUser;
import com.hospital.service.UserService;


@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<AppUser> register(
            @RequestBody AppUser user) {
    	System.err.println("in userservice controller");

        AppUser savedUser = service.register(user);

        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

}