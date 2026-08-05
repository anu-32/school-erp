package com.erp.school_erp.security;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.erp.school_erp.entity.User;
import com.erp.school_erp.repository.UserRepository;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;

    public JwtFilter(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {
    	
    	String path = request.getServletPath();

    	if (path.equals("/users/login")
    	        || path.startsWith("/swagger-ui")
    	        || path.startsWith("/v3/api-docs")) {

    	    filterChain.doFilter(request, response);
    	    return;
    	}

        String authHeader = request.getHeader("Authorization");
        
        System.out.println("AUTH HEADER = " + authHeader);


        if (authHeader != null &&
                authHeader.startsWith("Bearer ")) {

            String token = authHeader.substring(7);
            
            System.out.println("TOKEN = [" + token + "]");


            try {

                String username = JwtUtil.extractUsername(token);

                User user = userRepository.findByUsername(username);

                if (user != null) {

                    List<GrantedAuthority> authorities =
                            List.of(
                                    new SimpleGrantedAuthority(
                                            "ROLE_" + user.getRole().getName()
                                    )
                            );

                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    username,
                                    null,
                                    authorities);

                    SecurityContextHolder.getContext()
                            .setAuthentication(authentication);
                }

            } catch (Exception e) {

                e.printStackTrace();   // <-- Add this line

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

                response.getWriter().write("Invalid Token");

                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}