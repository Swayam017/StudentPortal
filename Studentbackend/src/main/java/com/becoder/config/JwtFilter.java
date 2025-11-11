package com.becoder.config;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import com.becoder.repository.UserRepository;
import com.becoder.service.JwtService;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired private JwtService jwtService;
    @Autowired private UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // ✅ SKIP JWT CHECK FOR REGISTER + LOGIN PATHS
        String path = request.getServletPath();
        if (path.startsWith("/api/auth")) {
            filterChain.doFilter(request, response);
            return;
        }

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ") &&
        !header.equals("Bearer null") &&
        !header.equals("Bearer undefined")) {

            String token = header.substring(7);

            if (jwtService.validateToken(token)) {
                String username = jwtService.extractUsername(token);

                var userOpt = userRepository.findByUsername(username);

                if (userOpt.isPresent() && SecurityContextHolder.getContext().getAuthentication() == null) {
                	var userDetails = new CustomUserDetails(userOpt.get());
                	var auth = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                	SecurityContextHolder.getContext().setAuthentication(auth);

                }
            }
        }

        filterChain.doFilter(request, response);
    }
}
