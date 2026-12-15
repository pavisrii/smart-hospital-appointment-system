
package com.hospital.appointment_system.service;

import com.hospital.appointment_system.entity.doctor;
import com.hospital.appointment_system.repository.doctorrepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class doctorservice {

    private final doctorrepository doctorrepository;

    public doctorservice(doctorrepository doctorrepository) {
        this.doctorrepository = doctorrepository;
    }

    // Add doctor
    public doctor adddoctor(doctor d) {
        return doctorrepository.save(d);
    }

    // Get all doctors
    public List<doctor> getalldoctors() {
        return doctorrepository.findAll();
    }

    // Get doctor by ID
    public doctor getdoctorbyid(Long id) {
        return doctorrepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("doctor not found"));
    }

    // Update doctor
    public doctor updatedoctor(Long id, doctor updateddoctor) {

        doctor existingdoctor = doctorrepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("doctor not found"));

        existingdoctor.setFullname(updateddoctor.getFullname());
        existingdoctor.setSpecialization(updateddoctor.getSpecialization());
        existingdoctor.setEmail(updateddoctor.getEmail());
        existingdoctor.setPhone(updateddoctor.getPhone());
        existingdoctor.setExperience(updateddoctor.getExperience());
        existingdoctor.setConsultationFee(updateddoctor.getConsultationFee());
        existingdoctor.setAvailable(updateddoctor.isAvailable());

        return doctorrepository.save(existingdoctor);
    }

    // Delete doctor
    public void deletedoctor(Long id) {
        doctorrepository.deleteById(id);
    }
}
