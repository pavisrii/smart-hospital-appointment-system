

package com.hospital.appointment_system.service;

import com.hospital.appointment_system.dto.loginrequest;
import com.hospital.appointment_system.dto.loginresponse;
import com.hospital.appointment_system.entity.user;
import com.hospital.appointment_system.repository.userrepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class authenticationservice {

    private final userrepository userrepository;
    private final PasswordEncoder passwordEncoder;
    private final jwtservice jwtservice;

    public authenticationservice(
            userrepository userrepository,
            PasswordEncoder passwordEncoder,
            jwtservice jwtservice) {

        this.userrepository = userrepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtservice = jwtservice;
    }

    public loginresponse login(loginrequest request) {

        user existingUser = userrepository.findByEmail(request.getEmail())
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

        return new loginresponse(
                token,
                existingUser.getEmail(),
                existingUser.getRole()
        );
    }
}
