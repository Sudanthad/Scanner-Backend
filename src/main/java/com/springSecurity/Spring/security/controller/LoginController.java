package com.springSecurity.Spring.security.controller;
import org.springframework.web.bind.annotation.PostMapping;

import com.springSecurity.Spring.security.dto.LoginRequest;
import com.springSecurity.Spring.security.dto.LoginResponse;
import com.springSecurity.Spring.security.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class LoginController {
    @Autowired
    private JwtService jwtService;

    @PostMapping("/authenticate")
 public LoginResponse createJwtTokenAndLogin(@RequestBody LoginRequest loginRequest ) throws Exception{
        System.out.println(loginRequest);
        return jwtService.createJwtToken(loginRequest);
    }
}
