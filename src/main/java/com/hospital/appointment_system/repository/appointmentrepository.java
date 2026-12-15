
package com.hospital.appointment_system.repository;

import com.hospital.appointment_system.entity.appointment;
import com.hospital.appointment_system.entity.doctor;
import com.hospital.appointment_system.entity.patient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface appointmentrepository
        extends JpaRepository<appointment, Long> {

    boolean existsByDoctorAndAppointmentDateAndAppointmentTimeAndStatus(
            doctor d,
            LocalDate appointmentDate,
            LocalTime appointmentTime,
            String status
    );

    boolean existsByDoctorAndAppointmentDateAndAppointmentTimeAndStatusAndIdNot(
            doctor doctor,
            LocalDate appointmentDate,
            LocalTime appointmentTime,
            String status,
            Long id
    );
    // Get booked appointments by doctor and date
    List<appointment> findByDoctorAndAppointmentDateAndStatus(
            doctor doctor,
            LocalDate appointmentDate,
            String status
    );
    // Get appointment history by patient
    List<appointment> findByPatient(patient patient);

    // Get appointment schedule by doctor
    List<appointment> findByDoctor(doctor doctor);

}
