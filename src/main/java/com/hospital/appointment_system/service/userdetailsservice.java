
package com.hospital.appointment_system.service;

import com.hospital.appointment_system.entity.user;
import com.hospital.appointment_system.repository.userrepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class userdetailsservice implements UserDetailsService {

    private final userrepository userrepository;

    public userdetailsservice(userrepository userrepository) {
        this.userrepository = userrepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        user existingUser = userrepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(existingUser.getEmail())
                .password(existingUser.getPassword())
                .roles(existingUser.getRole())
                .build();
    }
}
