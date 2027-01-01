
package com.hospital.appointment_system.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class passwordhashgenerator {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();

        String hash = encoder.encode("Admin@12345");

        System.out.println(hash);
    }
}