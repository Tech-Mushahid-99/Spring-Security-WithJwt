package com.generate.filter;



import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.generate.helper.JwtHelper;
import com.generate.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService service;

    @Autowired
    private JwtHelper helper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String headerToken = request.getHeader("Authorization");
        String token = null;
        String username = null;

        if (headerToken != null && headerToken.startsWith("Bearer ")) {
            token = headerToken.substring(7).trim();
            System.out.println("Received Token: " + token);

            long count = token.chars().filter(ch -> ch == '.').count();
            System.out.println("Dot count: " + count);

            if (token.isEmpty() || count != 2) {
                System.out.println("Invalid token format, skipping...");
                filterChain.doFilter(request, response);
                return;
            }

            try {
                username = helper.extractUserName(token);
            } catch (Exception e) {
                System.out.println("Error extracting username from token: " + e.getMessage());
                filterChain.doFilter(request, response);
                return;
            }
        } else {
            System.out.println("No Authorization header or Bearer token");
        }

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = service.loadUserByUsername(username);

            if (helper.isTokenValid(token, userDetails.getUsername())) {
                UsernamePasswordAuthenticationToken usernamePass = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                usernamePass.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(usernamePass);
            }
        }

        filterChain.doFilter(request, response);
    }
}
