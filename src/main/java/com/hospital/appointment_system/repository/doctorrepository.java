
package com.hospital.appointment_system.repository;

import com.hospital.appointment_system.entity.doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface doctorrepository extends JpaRepository<doctor, Long> {

}
