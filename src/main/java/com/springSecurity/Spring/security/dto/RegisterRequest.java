package com.springSecurity.Spring.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RegisterRequest {
    private String userName;
    private String userFirstName;
    private String userLastName;
    private String userPassword;
    private String userRoles;
}
