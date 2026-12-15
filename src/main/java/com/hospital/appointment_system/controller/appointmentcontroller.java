
package com.hospital.appointment_system.controller;

import com.hospital.appointment_system.entity.appointment;
import com.hospital.appointment_system.service.appointmentservice;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

@RestController
@RequestMapping("/api/appointments")
public class appointmentcontroller {

    private final appointmentservice appointmentservice;

    public appointmentcontroller(appointmentservice appointmentservice) {
        this.appointmentservice = appointmentservice;
    }

    // Book appointment
    @PostMapping
    public ResponseEntity<appointment> bookappointment(
            @RequestParam Long patientid,
            @RequestParam Long doctorid,
            @RequestBody appointment a) {

        appointment saved = appointmentservice.bookappointment(
                patientid, doctorid, a);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Get all appointments
    @GetMapping
    public List<appointment> getallappointments() {
        return appointmentservice.getallappointments();
    }

    // Get appointment by ID
    @GetMapping("/{id}")
    public appointment getappointmentbyid(@PathVariable Long id) {
        return appointmentservice.getappointmentbyid(id);
    }

    // Cancel appointment
    @PutMapping("/{id}/cancel")
    public appointment cancelappointment(@PathVariable Long id) {
        return appointmentservice.cancelappointment(id);
    }

    // Reschedule appointment
    @PutMapping("/{id}/reschedule")
    public appointment rescheduleappointment(
            @PathVariable Long id,
            @RequestParam LocalDate newDate,
            @RequestParam LocalTime newTime) {

        return appointmentservice.rescheduleappointment(
                id, newDate, newTime);
    }

    // Get appointment history by patient ID
    @GetMapping("/patient/{patientid}")
    public List<appointment> getpatientappointmenthistory(
            @PathVariable Long patientid) {

        return appointmentservice.getpatientappointmenthistory(patientid);
    }

    // Get appointment schedule by doctor ID
    @GetMapping("/doctor/{doctorid}")
    public List<appointment> getdoctorappointmenthistory(
            @PathVariable Long doctorid) {

        return appointmentservice.getdoctorappointmenthistory(doctorid);
    }
}
