package com.hospital.appointment_system.dto;

import java.time.LocalTime;

public class appointmentslotresponse {

    private LocalTime time;
    private String status;
    private boolean available;

    public appointmentslotresponse(
            LocalTime time,
            String status,
            boolean available) {

        this.time = time;
        this.status = status;
        this.available = available;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getStatus() {
        return status;
    }

    public boolean isAvailable() {
        return available;
    }
}