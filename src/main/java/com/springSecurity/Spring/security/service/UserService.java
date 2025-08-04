package com.springSecurity.Spring.security.service;

import com.springSecurity.Spring.security.dto.RegisterRequest;
import com.springSecurity.Spring.security.entity.Role;
import com.springSecurity.Spring.security.entity.User;
import com.springSecurity.Spring.security.repo.RoleRepo;
import com.springSecurity.Spring.security.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RoleRepo roleRepo;
@Autowired
private PasswordEncoder passwordEncoder;
    public User registerNewUser(RegisterRequest registerRequest) {
        if (!userRepo.existsById(registerRequest.getUserName())) {
            User user = new User();
            user.setUserName(registerRequest.getUserName());
            user.setUserPassword(getEncodePassword(registerRequest.getUserPassword()));
            user.setUserFirstName(registerRequest.getUserFirstName());
            user.setUserLastName(registerRequest.getUserLastName());

            Set<Role> adminRole = new HashSet<>();

            if (registerRequest.getUserRoles().equalsIgnoreCase("USER")){
                Role role = new Role();
                role.setRoleName(registerRequest.getUserRoles());
                adminRole.add(role);
            }else {
throw new RuntimeException("no roles like this");
        }
user.setRole(adminRole);
            return userRepo.save(user);

    }
        throw new RuntimeException("Already Register This emailed");

    }

    public void initRoleAndUser() {
        Role adminRole = new Role();
        Role userRole = new Role();
        if (!roleRepo.existsById("ADMIN")) {
            adminRole.setRoleName("ADMIN");
            adminRole.setRoleDiscription("ADMIN ROLE");
            roleRepo.save(adminRole);
        }

        if (!roleRepo.existsById("USER")) {
            userRole.setRoleName("USER");
            userRole.setRoleDiscription("USER ROLE");
            roleRepo.save(userRole);

        }
        if (!userRepo.existsById("ADMIN123")){
        User user=new User();
    user.setUserName("ADMIN123");
    user.setUserFirstName("SUDANTHA");
    user.setUserLastName("DAYANANDA");
    user.setUserPassword(getEncodePassword("ADMIN@123"));

        Set<Role>adminRoles=new HashSet<>();
        adminRoles.add(adminRole);

        user.setRole(adminRoles);
        userRepo.save(user);
    }
        if (!userRepo.existsById("USER123")){
            User user=new User();
            user.setUserName("USER123");
            user.setUserFirstName("SUDANTHA");
            user.setUserLastName("DAYANANDA");
            user.setUserPassword(getEncodePassword("USER@123"));

            Set<Role>userRoles=new HashSet<>();
            userRoles.add(userRole);

            user.setRole(userRoles);
            userRepo.save(user);
}}
public String getEncodePassword(String password){
        return passwordEncoder.encode(password);
}
}
