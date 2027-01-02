
package com.hospital.appointment_system.service;

import com.hospital.appointment_system.entity.appointment;
import com.hospital.appointment_system.entity.patient;
import com.hospital.appointment_system.entity.doctor;

import com.hospital.appointment_system.repository.appointmentrepository;
import com.hospital.appointment_system.repository.patientrepository;
import com.hospital.appointment_system.repository.doctorrepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional
public class appointmentservice {

    private final appointmentrepository appointmentrepository;
    private final patientrepository patientrepository;
    private final doctorrepository doctorrepository;

    public appointmentservice(
            appointmentrepository appointmentrepository,
            patientrepository patientrepository,
            doctorrepository doctorrepository) {

        this.appointmentrepository = appointmentrepository;
        this.patientrepository = patientrepository;
        this.doctorrepository = doctorrepository;
    }

    // ==========================================
    // BOOK APPOINTMENT
    // ==========================================

    public appointment bookappointment(
            Long patientid,
            String email,
            Long doctorid,
            appointment newappointment) {

        patient p = patientrepository.findById(patientid)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found"));

        if (email == null ||
                !p.getEmail().equalsIgnoreCase(email.trim())) {

            throw new RuntimeException(
                    "Patient ID and email do not match");
        }

        doctor d = doctorrepository.findById(doctorid)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        if (!d.isAvailable()) {
            throw new RuntimeException("Doctor is not available");
        }

        validateAppointmentDateTime(
                newappointment.getAppointmentDate(),
                newappointment.getAppointmentTime()
        );

        boolean alreadybooked =
                appointmentrepository
                        .existsByDoctorAndAppointmentDateAndAppointmentTimeAndStatus(
                                d,
                                newappointment.getAppointmentDate(),
                                newappointment.getAppointmentTime(),
                                "BOOKED"
                        );

        if (alreadybooked) {
            throw new RuntimeException(
                    "This time slot is already booked");
        }

        newappointment.setPatient(p);
        newappointment.setDoctor(d);
        newappointment.setStatus("BOOKED");

        return appointmentrepository.save(newappointment);
    }

    // ==========================================
    // AUTOMATIC APPOINTMENT COMPLETION
    // ==========================================

    private void updatePastAppointments(
            List<appointment> appointments) {

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();

        for (appointment a : appointments) {

            if ("BOOKED".equalsIgnoreCase(a.getStatus())
                    && a.getAppointmentDate() != null
                    && a.getAppointmentTime() != null) {

                boolean appointmentPassed =
                        a.getAppointmentDate().isBefore(today)
                                || (a.getAppointmentDate().equals(today)
                                && !a.getAppointmentTime().isAfter(now));

                if (appointmentPassed) {

                    a.setStatus("COMPLETED");

                    appointmentrepository.save(a);
                }
            }
        }
    }

    // ==========================================
    // GET ALL APPOINTMENTS
    // ==========================================

    public List<appointment> getallappointments() {

        List<appointment> appointments =
                appointmentrepository.findAll();

        updatePastAppointments(appointments);

        return appointments;
    }

    // ==========================================
    // GET APPOINTMENT BY ID
    // ==========================================

    public appointment getappointmentbyid(Long id) {

        return appointmentrepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Appointment not found"));
    }

    // ==========================================
    // CANCEL APPOINTMENT
    // ==========================================

    public appointment cancelappointment(Long id) {

        appointment a = getappointmentbyid(id);

        a.setStatus("CANCELLED");

        return appointmentrepository.save(a);
    }

    // ==========================================
    // RESCHEDULE APPOINTMENT
    // ==========================================

    public appointment rescheduleappointment(
            Long id,
            LocalDate newDate,
            LocalTime newTime) {

        appointment a = getappointmentbyid(id);

        if (!"BOOKED".equals(a.getStatus())) {

            throw new RuntimeException(
                    "Only booked appointments can be rescheduled");
        }

        validateAppointmentDateTime(newDate, newTime);

        boolean alreadybooked =
                appointmentrepository
                        .existsByDoctorAndAppointmentDateAndAppointmentTimeAndStatusAndIdNot(
                                a.getDoctor(),
                                newDate,
                                newTime,
                                "BOOKED",
                                id
                        );

        if (alreadybooked) {

            throw new RuntimeException(
                    "This time slot is already booked");
        }

        a.setAppointmentDate(newDate);
        a.setAppointmentTime(newTime);

        return appointmentrepository.save(a);
    }

    // ==========================================
    // GET PATIENT APPOINTMENT HISTORY
    // ==========================================

    public List<appointment> getpatientappointmenthistory(
            Long patientid) {

        patient p = patientrepository.findById(patientid)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found"));

        List<appointment> appointments =
                appointmentrepository.findByPatient(p);

        updatePastAppointments(appointments);

        return appointments;
    }

    // ==========================================
    // GET DOCTOR APPOINTMENT HISTORY
    // ==========================================

    public List<appointment> getdoctorappointmenthistory(
            Long doctorid) {

        doctor d = doctorrepository.findById(doctorid)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        List<appointment> appointments =
                appointmentrepository.findByDoctor(d);

        updatePastAppointments(appointments);

        return appointments;
    }

    // ==========================================
    // VALIDATE APPOINTMENT DATE AND TIME
    // ==========================================

    private void validateAppointmentDateTime(
            LocalDate date,
            LocalTime time) {

        if (date == null || time == null) {

            throw new RuntimeException(
                    "Appointment date and time are required");
        }

        if (date.isBefore(LocalDate.now())) {

            throw new RuntimeException(
                    "Appointment date cannot be in the past");
        }

        if (date.equals(LocalDate.now())
                && time.isBefore(LocalTime.now())) {

            throw new RuntimeException(
                    "Appointment time cannot be in the past");
        }

        List<LocalTime> validSlots = List.of(

                LocalTime.of(9, 0),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0),
                LocalTime.of(12, 0),
                LocalTime.of(14, 0),
                LocalTime.of(15, 0),
                LocalTime.of(16, 0),
                LocalTime.of(17, 0)
        );

        if (!validSlots.contains(time)) {

            throw new RuntimeException(
                    "Invalid appointment time slot");
        }
    }
}
