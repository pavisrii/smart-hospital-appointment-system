
package com.hospital.appointment_system.controller;

import com.hospital.appointment_system.dto.loginrequest;
import com.hospital.appointment_system.dto.loginresponse;
import com.hospital.appointment_system.dto.registrationrequest;
import com.hospital.appointment_system.entity.patient;
import com.hospital.appointment_system.entity.user;
import com.hospital.appointment_system.repository.patientrepository;
import com.hospital.appointment_system.repository.userrepository;
import com.hospital.appointment_system.service.authenticationservice;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class usercontroller {

    private final userrepository userrepository;
    private final patientrepository patientrepository;
    private final PasswordEncoder passwordEncoder;
    private final authenticationservice authenticationservice;

    public usercontroller(
            userrepository userrepository,
            patientrepository patientrepository,
            PasswordEncoder passwordEncoder,
            authenticationservice authenticationservice) {

        this.userrepository = userrepository;
        this.patientrepository = patientrepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationservice = authenticationservice;
    }

    // Patient Registration
    @PostMapping("/register")
    @Transactional
    public ResponseEntity<String> register(
            @RequestBody registrationrequest request) {

        if (request.getFullname() == null || request.getFullname().isBlank()
                || request.getEmail() == null || request.getEmail().isBlank()
                || request.getPassword() == null || request.getPassword().isBlank()
                || request.getPhone() == null || request.getPhone().isBlank()
                || request.getAge() < 1 || request.getAge() > 120) {

            return ResponseEntity.badRequest()
                    .body("Please provide valid registration details");
        }

        String email = request.getEmail().trim().toLowerCase();

        if (userrepository.existsByEmail(email)
                || patientrepository.existsByEmail(email)) {

            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Email already registered");
        }

        user newUser = new user();
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        newUser.setRole("PATIENT");

        userrepository.save(newUser);

        patient newPatient = new patient(
                request.getFullname().trim(),
                email,
                request.getPhone().trim(),
                request.getAge(),
                request.getGender()
        );

        patient savedPatient = patientrepository.save(newPatient);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Registration successful!\n"
                        + "Your Patient ID is: " + savedPatient.getId()
                        + "\nPlease save this ID for booking appointments.");
    }

    // Patient Login
    @PostMapping("/login")
    public ResponseEntity<loginresponse> login(
            @RequestBody loginrequest request) {

        loginresponse response = authenticationservice.login(request);

        return ResponseEntity.ok(response);
    }
}