
package com.hospital.appointment_system.service;

import com.hospital.appointment_system.dto.loginrequest;
import com.hospital.appointment_system.dto.loginresponse;
import com.hospital.appointment_system.entity.user;
import com.hospital.appointment_system.entity.patient;
import com.hospital.appointment_system.repository.userrepository;
import com.hospital.appointment_system.repository.patientrepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class authenticationservice {

    private final userrepository userrepository;
    private final patientrepository patientrepository;
    private final PasswordEncoder passwordEncoder;
    private final jwtservice jwtservice;

    public authenticationservice(
            userrepository userrepository,
            patientrepository patientrepository,
            PasswordEncoder passwordEncoder,
            jwtservice jwtservice) {

        this.userrepository = userrepository;
        this.patientrepository = patientrepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtservice = jwtservice;
    }

    public loginresponse login(loginrequest request) {

        user existingUser = userrepository
                .findByEmail(request.getEmail().trim().toLowerCase())
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                existingUser.getPassword())) {

            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtservice.generateToken(
                existingUser.getEmail(),
                existingUser.getRole()
        );

        Long patientId = null;

        if ("PATIENT".equalsIgnoreCase(existingUser.getRole())) {

            patient existingPatient = patientrepository
                    .findByEmail(existingUser.getEmail())
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Patient profile not found for this account"
                            ));

            patientId = existingPatient.getId();
        }

        return new loginresponse(
                token,
                existingUser.getEmail(),
                existingUser.getRole(),
                patientId
        );
    }
}
