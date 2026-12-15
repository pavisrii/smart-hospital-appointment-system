
package com.hospital.appointment_system.service;

import com.hospital.appointment_system.entity.appointment;
import com.hospital.appointment_system.entity.patient;
import com.hospital.appointment_system.entity.doctor;

import com.hospital.appointment_system.repository.appointmentrepository;
import com.hospital.appointment_system.repository.patientrepository;
import com.hospital.appointment_system.repository.doctorrepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class appointmentservice {

    private final appointmentrepository appointmentrepository;
    private final patientrepository patientrepository;
    private final doctorrepository doctorrepository;

    public appointmentservice(
            appointmentrepository appointmentrepository,
            patientrepository patientrepository,
            doctorrepository doctorrepository) {

        this.appointmentrepository = appointmentrepository;
        this.patientrepository = patientrepository;
        this.doctorrepository = doctorrepository;
    }

    // Book appointment
    public appointment bookappointment(
            Long patientid,
            Long doctorid,
            appointment newappointment) {

        patient p = patientrepository.findById(patientid)
                .orElseThrow(() ->
                        new RuntimeException("patient not found"));

        doctor d = doctorrepository.findById(doctorid)
                .orElseThrow(() ->
                        new RuntimeException("doctor not found"));

        if (!d.isAvailable()) {
            throw new RuntimeException("doctor is not available");
        }

        validateAppointmentDateTime(
                newappointment.getAppointmentDate(),
                newappointment.getAppointmentTime()
        );

        boolean alreadybooked =
                appointmentrepository.existsByDoctorAndAppointmentDateAndAppointmentTimeAndStatus(
                        d,
                        newappointment.getAppointmentDate(),
                        newappointment.getAppointmentTime(),
                        "BOOKED"
                );

        if (alreadybooked) {
            throw new RuntimeException(
                    "this time slot is already booked");
        }

        newappointment.setPatient(p);
        newappointment.setDoctor(d);
        newappointment.setStatus("BOOKED");

        return appointmentrepository.save(newappointment);
    }

    // Get all appointments
    public List<appointment> getallappointments() {
        return appointmentrepository.findAll();
    }

    // Get appointment by ID
    public appointment getappointmentbyid(Long id) {
        return appointmentrepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("appointment not found"));
    }

    // Cancel appointment
    public appointment cancelappointment(Long id) {
        appointment a = getappointmentbyid(id);
        a.setStatus("CANCELLED");
        return appointmentrepository.save(a);
    }

    // Reschedule appointment
    public appointment rescheduleappointment(
            Long id,
            LocalDate newDate,
            LocalTime newTime) {

        appointment a = getappointmentbyid(id);

        if (!"BOOKED".equals(a.getStatus())) {
            throw new RuntimeException(
                    "only booked appointments can be rescheduled");
        }

        validateAppointmentDateTime(newDate, newTime);
        boolean alreadybooked =
                appointmentrepository
                        .existsByDoctorAndAppointmentDateAndAppointmentTimeAndStatusAndIdNot(
                                a.getDoctor(),
                                newDate,
                                newTime,
                                "BOOKED",
                                id
                        );

        if (alreadybooked) {
            throw new RuntimeException(
                    "this time slot is already booked");
        }

        a.setAppointmentDate(newDate);
        a.setAppointmentTime(newTime);

        return appointmentrepository.save(a);
    }

    // Get appointment history by patient
    public List<appointment> getpatientappointmenthistory(
            Long patientid) {

        patient p = patientrepository.findById(patientid)
                .orElseThrow(() ->
                        new RuntimeException("patient not found"));

        return appointmentrepository.findByPatient(p);
    }

    // Get appointment schedule by doctor
    public List<appointment> getdoctorappointmenthistory(
            Long doctorid) {

        doctor d = doctorrepository.findById(doctorid)
                .orElseThrow(() ->
                        new RuntimeException("doctor not found"));

        return appointmentrepository.findByDoctor(d);
    }

    private void validateAppointmentDateTime(
            LocalDate date,
            LocalTime time) {

        if (date == null || time == null) {
            throw new RuntimeException(
                    "appointment date and time are required");
        }

        if (date.isBefore(LocalDate.now())) {
            throw new RuntimeException(
                    "appointment date cannot be in the past");
        }

        if (date.equals(LocalDate.now())
                && time.isBefore(LocalTime.now())) {
            throw new RuntimeException(
                    "appointment time cannot be in the past");
        }

        List<LocalTime> validSlots = List.of(
                LocalTime.of(9, 0),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0),
                LocalTime.of(12, 0),
                LocalTime.of(14, 0),
                LocalTime.of(15, 0),
                LocalTime.of(16, 0),
                LocalTime.of(17, 0)
        );

        if (!validSlots.contains(time)) {
            throw new RuntimeException(
                    "invalid appointment time slot");
        }
    }
}
