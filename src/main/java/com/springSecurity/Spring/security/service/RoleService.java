package com.springSecurity.Spring.security.service;

import com.springSecurity.Spring.security.entity.Role;
import com.springSecurity.Spring.security.repo.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    @Autowired
    private RoleRepo roleRepo;
    public Role createNewRole(Role role){
        return roleRepo.save(role);
    }
}
