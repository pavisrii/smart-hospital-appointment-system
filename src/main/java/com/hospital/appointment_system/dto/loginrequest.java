package com.hospital.appointment_system.dto;



public class loginrequest {

    private String email;
    private String password;

    public loginrequest() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
