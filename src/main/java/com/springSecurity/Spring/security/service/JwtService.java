package com.springSecurity.Spring.security.service;

import com.springSecurity.Spring.security.dto.LoginRequest;
import com.springSecurity.Spring.security.dto.LoginResponse;
import com.springSecurity.Spring.security.entity.User;
import com.springSecurity.Spring.security.repo.UserRepo;
import com.springSecurity.Spring.security.utill.JwtUtill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class JwtService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

  @Autowired
    private AuthenticationManager authenticationManager;

  @Autowired
  private JwtUtill jwtUtill;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=userRepo.findById(username).get();
        if (user != null){
            return new org.springframework.security.core.userdetails.User(
                    user.getUserName(),
                    user.getUserPassword(),
                    getAuthorities(user)
            );

        }else {
            throw new UsernameNotFoundException("USERNAME NOT FOUND WITH USERNAME" + username);
        }
    }
    private Set getAuthorities(User user){
        Set<SimpleGrantedAuthority>authority = new HashSet<>();
        user.getRole().forEach(role -> {
            authority.add(new SimpleGrantedAuthority("ROLE_"+role.getRoleName()));
        });
        return authority;
    }

    public LoginResponse createJwtToken(LoginRequest loginRequest) throws Exception {
        String userName=loginRequest.getUserName();
        String userPassword=loginRequest.getUserPassword();

        authenticate(userName,userPassword);
UserDetails userDetails=loadUserByUsername(userName);
String newGenerateToken= jwtUtill.generateToken(userDetails);
        System.out.println(newGenerateToken);
User user=userRepo.findById(userName).get();

LoginResponse loginResponse=new LoginResponse(
        user,
        newGenerateToken
);
return loginResponse;
    }
    private void authenticate(String userName,String userPassword )throws Exception{
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userName,userPassword));
        }catch (BadCredentialsException e){
throw new Exception("INVALID CREDENTIALS",e);
        }
    }
}
