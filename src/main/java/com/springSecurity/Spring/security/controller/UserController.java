package com.springSecurity.Spring.security.controller;

import com.springSecurity.Spring.security.dto.RegisterRequest;
import com.springSecurity.Spring.security.entity.User;
import com.springSecurity.Spring.security.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register-new-user")
    public User registerNewUser(@RequestBody RegisterRequest registerRequest){
        return userService.registerNewUser(registerRequest);
    }
    @PostConstruct
    public void initRoleAndUser(){
        userService.initRoleAndUser();
    }
    @GetMapping("/for-admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String forAdmin(){
        return "THIS ONLY FOR ADMIN";
    }
    @GetMapping("/for-user")
    @PreAuthorize("hasRole('USER')")
    public String forUser(){
        return "THIS ONLY FOR USER";
    }
}
