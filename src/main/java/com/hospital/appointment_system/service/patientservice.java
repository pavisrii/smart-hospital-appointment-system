
package com.hospital.appointment_system.service;

import com.hospital.appointment_system.entity.patient;
import com.hospital.appointment_system.repository.patientrepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class patientservice {

    private final patientrepository patientrepository;

    public patientservice(patientrepository patientrepository) {
        this.patientrepository = patientrepository;
    }

    // Register patient
    public patient registerpatient(patient p) {
        return patientrepository.save(p);
    }

    // Get all patients
    public List<patient> getallpatients() {
        return patientrepository.findAll();
    }

    // Get patient by ID
    public patient getpatientbyid(Long id) {
        return patientrepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found"));
    }

    // Get logged-in patient by email
    public patient getpatientbyemail(String email) {
        return patientrepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Patient profile not found"));
    }

    // Update patient
    public patient updatepatient(Long id, patient updatedpatient) {

        patient existingpatient = getpatientbyid(id);

        existingpatient.setFullname(updatedpatient.getFullname());
        existingpatient.setEmail(updatedpatient.getEmail());
        existingpatient.setPhone(updatedpatient.getPhone());
        existingpatient.setAge(updatedpatient.getAge());
        existingpatient.setGender(updatedpatient.getGender());

        return patientrepository.save(existingpatient);
    }

    // Delete patient
    public void deletepatient(Long id) {

        patient existingpatient = getpatientbyid(id);

        patientrepository.delete(existingpatient);
    }
}
