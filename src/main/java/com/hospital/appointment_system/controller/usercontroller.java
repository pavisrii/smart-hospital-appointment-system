
package com.hospital.appointment_system.controller;

import com.hospital.appointment_system.entity.user;
import com.hospital.appointment_system.repository.userrepository;
import com.hospital.appointment_system.dto.loginrequest;
import com.hospital.appointment_system.dto.loginresponse;
import com.hospital.appointment_system.service.authenticationservice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class usercontroller {

    private final userrepository userrepository;
    private final PasswordEncoder passwordEncoder;
    private final authenticationservice authenticationservice;

    public usercontroller(
            userrepository userrepository,
            PasswordEncoder passwordEncoder,
            authenticationservice authenticationservice) {

        this.userrepository = userrepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationservice = authenticationservice;
    }

    // Patient Registration
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody user newUser) {

        if (userrepository.existsByEmail(newUser.getEmail())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Email already registered");
        }

        newUser.setPassword(
                passwordEncoder.encode(newUser.getPassword())
        );

        newUser.setRole("PATIENT");

        userrepository.save(newUser);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Patient registered successfully");
    }

    // Patient Login
    @PostMapping("/login")
    public ResponseEntity<loginresponse> login(
            @RequestBody loginrequest request) {

        loginresponse response = authenticationservice.login(request);

        return ResponseEntity.ok(response);
    }
}
