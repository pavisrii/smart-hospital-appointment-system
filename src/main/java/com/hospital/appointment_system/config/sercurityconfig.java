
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

                        // Public frontend
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/dashboard.html",
                                "/style.css",
                                "/script.js"
                        ).permitAll()

                        // Public login and registration
                        .requestMatchers("/api/auth/**").permitAll()

                        // Public doctor browsing
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/doctors",
                                "/api/doctors/**"
                        ).permitAll()

                        // Public appointment booking
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/appointments"
                        ).permitAll()

                        // Admin access
                        .requestMatchers(
                                "/api/admin",
                                "/api/admin/**"
                        ).hasRole("ADMIN")

                        // Patient management
                        .requestMatchers(
                                "/api/patients",
                                "/api/patients/**"
                        ).hasAnyRole("PATIENT", "ADMIN")

                        // Other doctor operations
                        .requestMatchers(
                                "/api/doctors",
                                "/api/doctors/**"
                        ).hasAnyRole("DOCTOR", "ADMIN")

                        // Other appointment operations
                        .requestMatchers(
                                "/api/appointments",
                                "/api/appointments/**"
                        ).hasAnyRole("PATIENT", "DOCTOR", "ADMIN")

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
