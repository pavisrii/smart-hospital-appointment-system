
package com.hospital.appointment_system.controller;

import com.hospital.appointment_system.entity.patient;
import com.hospital.appointment_system.service.patientservice;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class patientcontroller {

    private final patientservice patientservice;

    public patientcontroller(patientservice patientservice) {
        this.patientservice = patientservice;
    }

    // register patient
    @PostMapping
    public ResponseEntity<patient> registerpatient(
            @RequestBody patient p) {

        patient saved = patientservice.registerpatient(p);

        return new ResponseEntity<>(
                saved, HttpStatus.CREATED);
    }

    // get all patients
    @GetMapping
    public List<patient> getallpatients() {
        return patientservice.getallpatients();
    }

    // get patient by id
    @GetMapping("/{id}")
    public patient getpatientbyid(@PathVariable Long id) {
        return patientservice.getpatientbyid(id);
    }

    // update patient
    @PutMapping("/{id}")
    public patient updatepatient(
            @PathVariable Long id,
            @RequestBody patient p) {

        return patientservice.updatepatient(id, p);
    }

    // delete patient
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletepatient(
            @PathVariable Long id) {

        patientservice.deletepatient(id);

        return ResponseEntity.ok("patient deleted successfully");
    }
}
