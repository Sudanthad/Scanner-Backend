package com.springSecurity.Spring.security.config;
import com.springSecurity.Spring.security.service.JwtService;
import com.springSecurity.Spring.security.utill.JwtUtill;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@Configuration
public class JwtRequestFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtill jwtUtill;

    @Autowired
   private JwtService jwtService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        final String requestHeader = request.getHeader("Authorization");

        String userName = null;
        String jwtToken = null;

        if (requestHeader != null && requestHeader.startsWith("Bearer")) {
        jwtToken = requestHeader.substring(7);
        try {
            userName = jwtUtill.getUserNameFromToken(jwtToken);
        } catch (IllegalArgumentException e) {
            System.out.println("Unable to get JWT token");
        } catch (ExpiredJwtException e) {
            System.out.println("JWT token is expired");
        }
    }else{
            System.out.println("JWT token is not started with Bearer");
        }



        if (userName!=null && SecurityContextHolder.getContext().getAuthentication() ==null){
            UserDetails userDetails=jwtService.loadUserByUsername(userName);

            if (jwtUtill.validateToken(jwtToken,userDetails)){
                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken=new UsernamePasswordAuthenticationToken(
                        userDetails,null,userDetails.getAuthorities()
                );
                usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
         SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
            }

        }
        filterChain.doFilter(request,response);
    }

}

