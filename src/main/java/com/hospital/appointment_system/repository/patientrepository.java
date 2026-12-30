
package com.hospital.appointment_system.repository;

import com.hospital.appointment_system.entity.patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface patientrepository extends JpaRepository<patient, Long> {

    boolean existsByEmail(String email);

    Optional<patient> findByEmail(String email);

}
