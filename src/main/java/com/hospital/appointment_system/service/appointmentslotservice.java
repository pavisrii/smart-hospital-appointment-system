package com.hospital.appointment_system.service;

import com.hospital.appointment_system.entity.appointment;
import com.hospital.appointment_system.entity.doctor;
import com.hospital.appointment_system.dto.appointmentslotresponse;

import com.hospital.appointment_system.repository.appointmentrepository;
import com.hospital.appointment_system.repository.doctorrepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;

@Service
public class appointmentslotservice {

    private final appointmentrepository appointmentrepository;
    private final doctorrepository doctorrepository;

    public appointmentslotservice(
            appointmentrepository appointmentrepository,
            doctorrepository doctorrepository) {

        this.appointmentrepository = appointmentrepository;
        this.doctorrepository = doctorrepository;
    }

    // Get all appointment slots with their status
    public List<appointmentslotresponse> getavailableslots(
            Long doctorid,
            LocalDate date) {

        // Check whether doctor exists
        doctor d = doctorrepository.findById(doctorid)
                .orElseThrow(() ->
                        new RuntimeException("doctor not found"));

        // Check doctor availability
        if (!d.isAvailable()) {
            throw new RuntimeException("doctor is not available");
        }

        // Check appointment date
        if (date.isBefore(LocalDate.now())) {
            throw new RuntimeException(
                    "appointment date cannot be in the past");
        }

        // Define hospital consultation timings
        List<LocalTime> allslots = List.of(
                LocalTime.of(9, 0),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0),
                LocalTime.of(12, 0),
                LocalTime.of(14, 0),
                LocalTime.of(15, 0),
                LocalTime.of(16, 0),
                LocalTime.of(17, 0)
        );

        // Get already booked appointments
        List<appointment> bookedappointments =
                appointmentrepository
                        .findByDoctorAndAppointmentDateAndStatus(
                                d, date, "BOOKED");

        // Extract booked time slots
        List<LocalTime> bookedslots = new ArrayList<>();

        for (appointment a : bookedappointments) {

            LocalTime bookedTime = a.getAppointmentTime()
                    .withMinute(0)
                    .withSecond(0)
                    .withNano(0);

            bookedslots.add(bookedTime);
        }

        // Create response containing every slot
        List<appointmentslotresponse> responses =
                new ArrayList<>();

        for (LocalTime slot : allslots) {

            boolean isAvailable = !bookedslots.contains(slot);

            String status = isAvailable
                    ? "AVAILABLE"
                    : "BOOKED";

            responses.add(
                    new appointmentslotresponse(
                            slot,
                            status,
                            isAvailable
                    )
            );
        }

        return responses;
    }
}