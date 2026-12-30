package com.hospital.appointment_system.repository;

import com.hospital.appointment_system.entity.patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface patientrepository extends JpaRepository<patient, Long> {

    boolean existsByEmail(String email);

}