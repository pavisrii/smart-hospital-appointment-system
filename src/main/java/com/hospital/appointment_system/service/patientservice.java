
package com.hospital.appointment_system.service;

import com.hospital.appointment_system.entity.patient;
import com.hospital.appointment_system.repository.patientrepository;

import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class patientservice {

    private final patientrepository patientrepository;

    public patientservice(patientrepository patientrepository) {
        this.patientrepository = patientrepository;
    }

    // register patient
    public patient registerpatient(patient p) {
        return patientrepository.save(p);
    }

    // get all patients
    public List<patient> getallpatients() {
        return patientrepository.findAll();
    }

    // get patient by id
    public patient getpatientbyid(Long id) {
        return patientrepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("patient not found"));
    }

    // update patient
    public patient updatepatient(Long id, @NonNull patient updatedpatient) {

        patient existingpatient = patientrepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("patient not found"));

        existingpatient.setFullname(updatedpatient.getFullname());
        existingpatient.setEmail(updatedpatient.getEmail());
        existingpatient.setPhone(updatedpatient.getPhone());
        existingpatient.setAge(updatedpatient.getAge());
        existingpatient.setGender(updatedpatient.getGender());

        return patientrepository.save(existingpatient);
    }

    // delete patient
    public void deletepatient(Long id) {
        patientrepository.deleteById(id);
    }
}
