
package com.hospital.appointment_system.controller;

import com.hospital.appointment_system.entity.patient;
import com.hospital.appointment_system.service.patientservice;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class patientcontroller {

    private final patientservice patientservice;

    public patientcontroller(patientservice patientservice) {
        this.patientservice = patientservice;
    }

    // Get the currently logged-in patient's profile
    @GetMapping("/me")
    public ResponseEntity<patient> getmyprofile(
            Authentication authentication) {

        String email = authentication.getName();

        patient loggedInPatient =
                patientservice.getpatientbyemail(email);

        return ResponseEntity.ok(loggedInPatient);
    }

    // Register patient
    @PostMapping
    public ResponseEntity<patient> registerpatient(
            @RequestBody patient p) {

        patient saved = patientservice.registerpatient(p);

        return new ResponseEntity<>(
                saved, HttpStatus.CREATED);
    }

    // Get all patients
    @GetMapping
    public List<patient> getallpatients() {
        return patientservice.getallpatients();
    }

    // Get patient by ID
    @GetMapping("/{id}")
    public patient getpatientbyid(@PathVariable Long id) {
        return patientservice.getpatientbyid(id);
    }

    // Update patient
    @PutMapping("/{id}")
    public patient updatepatient(
            @PathVariable Long id,
            @RequestBody patient p) {

        return patientservice.updatepatient(id, p);
    }

    // Delete patient
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletepatient(
            @PathVariable Long id) {

        patientservice.deletepatient(id);

        return ResponseEntity.ok("Patient deleted successfully");
    }
}
