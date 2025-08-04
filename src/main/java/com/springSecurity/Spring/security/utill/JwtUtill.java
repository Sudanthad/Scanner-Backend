package com.springSecurity.Spring.security.utill;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;


import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component

public class JwtUtill {
    private static final String SECRET_KEY = "123456";
    private static final int TOKEN_VALIDITY = 3600 * 5;

    public String getUserNameFromToken(String token) {
        return getClamFromToken(token, Claims::getSubject);
    }

    public <T> T getClamFromToken(String token, Function<Claims, T> clamResolver) {
       final Claims claims=getAllClaimsFromToken(token);
        return clamResolver.apply(claims);
    }
    private Claims getAllClaimsFromToken(String token){
        return Jwts.parser().setSigningKey(SECRET_KEY)
                .parseClaimsJws(token).getBody();

    }
    public boolean validateToken(String token, UserDetails userDetails){
        final String userName=getUserNameFromToken(token);

        return (userName.equals(userDetails.getUsername())&& !istokenExpired(token));
    }
    public boolean istokenExpired (String token){
        final Date expiration=getClamFromToken(token,Claims::getExpiration);
        return expiration.before(new Date());

    }
    public String generateToken(UserDetails userDetails){
        Map<String,Object>clams=new HashMap<>();
        return Jwts.builder()
                .setClaims(clams)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+TOKEN_VALIDITY*1000))
                .signWith(SignatureAlgorithm.HS512,SECRET_KEY)
                .compact();
    }}


