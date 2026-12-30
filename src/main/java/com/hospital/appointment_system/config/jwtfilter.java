
package com.hospital.appointment_system.config;

import com.hospital.appointment_system.service.jwtservice;
import com.hospital.appointment_system.service.userdetailsservice;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class jwtfilter extends OncePerRequestFilter {

    private final jwtservice jwtservice;
    private final userdetailsservice userdetailsservice;

    public jwtfilter(
            jwtservice jwtservice,
            userdetailsservice userdetailsservice) {

        this.jwtservice = jwtservice;
        this.userdetailsservice = userdetailsservice;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        System.out.println("JWT FILTER: " + request.getRequestURI());

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("JWT FILTER: No Bearer token");
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        try {
            if (jwtservice.validateToken(token)) {

                String email = jwtservice.extractEmail(token);

                UserDetails userDetails =
                        userdetailsservice.loadUserByUsername(email);

                System.out.println("JWT USER: " + email);
                System.out.println("JWT AUTHORITIES: " +
                        userDetails.getAuthorities());

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );

                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);

            } else {
                System.out.println("JWT FILTER: Invalid token");
            }

        } catch (Exception e) {
            System.out.println("JWT FILTER ERROR: " + e.getMessage());
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }
}
