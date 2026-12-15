
package com.hospital.appointment_system.controller;

import com.hospital.appointment_system.entity.doctor;
import com.hospital.appointment_system.service.doctorservice;

import org.springframework.web.bind.annotation.*;
        import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class doctorcontroller {

    private final doctorservice doctorservice;

    public doctorcontroller(doctorservice doctorservice) {
        this.doctorservice = doctorservice;
    }

    // Add doctor
    @PostMapping
    public ResponseEntity<doctor> adddoctor(@RequestBody doctor d) {
        doctor saved = doctorservice.adddoctor(d);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Get all doctors
    @GetMapping
    public List<doctor> getalldoctors() {
        return doctorservice.getalldoctors();
    }

    // Get doctor by ID
    @GetMapping("/{id}")
    public doctor getdoctorbyid(@PathVariable Long id) {
        return doctorservice.getdoctorbyid(id);
    }

    // Update doctor
    @PutMapping("/{id}")
    public doctor updatedoctor(
            @PathVariable Long id,
            @RequestBody doctor d) {
        return doctorservice.updatedoctor(id, d);
    }

    // Delete doctor
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletedoctor(@PathVariable Long id) {
        doctorservice.deletedoctor(id);
        return ResponseEntity.ok("doctor deleted successfully");
    }
}
