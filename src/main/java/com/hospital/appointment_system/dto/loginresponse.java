
package com.hospital.appointment_system.dto;

public class loginresponse {

    private String token;
    private String email;
    private String role;
    private Long patientId;

    public loginresponse() {
    }

    public loginresponse(
            String token,
            String email,
            String role,
            Long patientId) {

        this.token = token;
        this.email = email;
        this.role = role;
        this.patientId = patientId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }
}
