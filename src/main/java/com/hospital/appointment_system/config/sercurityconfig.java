
package com.hospital.appointment_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class sercurityconfig {

    private final jwtfilter jwtfilter;

    public sercurityconfig(jwtfilter jwtfilter) {
        this.jwtfilter = jwtfilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        // Public frontend pages
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/specialities.html",
                                "/department-details.html",
                                "/doctors.html",
                                "/dashboard.html",
                                "/patientdashboard.html",
                                "/profile.html",
                                "/login.html",
                                "/error"
                        ).permitAll()

                        // Public static resources
                        .requestMatchers(
                                "/style.css",
                                "/script.js",
                                "/images/**",
                                "/css/**",
                                "/js/**",
                                "/favicon.ico"
                        ).permitAll()

                        // Login and registration
                        .requestMatchers("/api/auth/**").permitAll()

                        // Public doctor browsing
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/doctors",
                                "/api/doctors/**"
                        ).permitAll()

                        // Appointment booking
                                .requestMatchers(
                                        HttpMethod.GET,
                                        "/api/appointments/available"
                                ).permitAll()
                        // Admin access
                        .requestMatchers(
                                "/api/admin",
                                "/api/admin/**"
                        ).hasRole("ADMIN")

                        // Medical Reports
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/medical-reports/patient/**"
                        ).hasAnyRole("PATIENT", "ADMIN")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/medical-reports"
                        ).hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/medical-reports/**"
                        ).hasRole("ADMIN")

                        // Patient APIs
                        .requestMatchers(
                                "/api/patients",
                                "/api/patients/**"
                        ).hasAnyRole("PATIENT", "ADMIN")

                        // Doctor management
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/doctors",
                                "/api/doctors/**"
                        ).hasAnyRole("DOCTOR", "ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/doctors",
                                "/api/doctors/**"
                        ).hasAnyRole("DOCTOR", "ADMIN")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/doctors",
                                "/api/doctors/**"
                        ).hasRole("ADMIN")

                        // Other appointment operations
                        .requestMatchers(
                                "/api/appointments",
                                "/api/appointments/**"
                        ).hasAnyRole("PATIENT", "DOCTOR", "ADMIN")

                        // All other requests
                        .anyRequest().authenticated()
                )

                .addFilterBefore(
                        jwtfilter,
                        UsernamePasswordAuthenticationFilter.class
                )

                .headers(headers ->
                        headers.frameOptions(frame -> frame.sameOrigin())
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
