package com.springSecurity.Spring.security.controller;

import com.springSecurity.Spring.security.entity.Role;
import com.springSecurity.Spring.security.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/role")
public class RoleController {
    @Autowired
    private RoleService roleService;

    @PostMapping("/create-new-role")
    public Role createNewRole(@RequestBody Role role){
        return roleService.createNewRole(role);
    }
}
