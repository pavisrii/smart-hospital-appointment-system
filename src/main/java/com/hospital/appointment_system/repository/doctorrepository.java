package com.hospital.appointment_system.repository;

import com.hospital.appointment_system.entity.doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface doctorrepository
        extends JpaRepository<doctor, Long> {

}