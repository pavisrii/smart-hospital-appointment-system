
package com.hospital.appointment_system.repository;

import com.hospital.appointment_system.entity.medicalreport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface medicalreportrepository
        extends JpaRepository<medicalreport, Long> {

    List<medicalreport> findByPatientId(Long patientId);
}
