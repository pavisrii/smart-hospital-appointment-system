
package com.hospital.appointment_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "doctors")
public class doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String fullname;

    @NotBlank
    private String specialization;

    @Column(length = 255)
    private String qualification;

    @Email
    @Column(unique = true)
    private String email;

    @NotBlank
    private String phone;

    @Min(0)
    private int experience;

    @DecimalMin("0.0")
    private double consultationFee;

    private boolean available;

    @Column(length = 500)
    private String photoUrl;

    // Default constructor
    public doctor() {
    }

    // Parameterized constructor
    public doctor(
            String fullname,
            String specialization,
            String email,
            String phone,
            int experience,
            double consultationFee,
            boolean available) {

        this.fullname = fullname;
        this.specialization = specialization;
        this.email = email;
        this.phone = phone;
        this.experience = experience;
        this.consultationFee = consultationFee;
        this.available = available;
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}
