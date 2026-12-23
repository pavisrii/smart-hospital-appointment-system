
package com.hospital.appointment_system.controller;
import com.hospital.appointment_system.entity.appointment;
import com.hospital.appointment_system.entity.doctor;
import com.hospital.appointment_system.service.appointmentservice;
import com.hospital.appointment_system.service.doctorservice;
import com.hospital.appointment_system.entity.patient;
import com.hospital.appointment_system.service.patientservice;
import org.springframework.web.bind.annotation.*;

        import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

@RestController
@RequestMapping("/api/admin")
public class admincontroller {

    private final patientservice patientservice;
    private final doctorservice doctorservice;
    private final appointmentservice appointmentservice;
    public admincontroller(
            patientservice patientservice,
            doctorservice doctorservice,
            appointmentservice appointmentservice) {

        this.patientservice = patientservice;
        this.doctorservice = doctorservice;
        this.appointmentservice = appointmentservice;
    }
    // Admin: View all doctors
    @GetMapping("/doctors")
    public List<doctor> getalldoctors() {
        return doctorservice.getalldoctors();
    }
    // Admin: View all patients
    @GetMapping("/patients")
    public List<patient> getallpatients() {
        return patientservice.getallpatients();
    }
    // Admin: Delete patient
    // Admin: View all appointments
    @GetMapping("/appointments")
    public List<appointment> getallappointments() {
        return appointmentservice.getallappointments();
    }
    @DeleteMapping("/patients/{id}")
    public String deletepatient(@PathVariable Long id) {

        patientservice.deletepatient(id);

        return "Patient deleted successfully";
    }// Admin: Delete doctor
    @DeleteMapping("/doctors/{id}")
    public String deletedoctor(@PathVariable Long id) {

        doctorservice.deletedoctor(id);

        return "Doctor deleted successfully";
    }
    // Admin: Cancel appointment
    @PutMapping("/appointments/{id}/cancel")
    public appointment cancelappointment(@PathVariable Long id) {

        return appointmentservice.cancelappointment(id);
    }
    // Admin: Reschedule appointment
    @PutMapping("/appointments/{id}/reschedule")
    public appointment rescheduleappointment(
            @PathVariable Long id,
            @RequestParam LocalDate newDate,
            @RequestParam LocalTime newTime) {

        return appointmentservice.rescheduleappointment(
                id, newDate, newTime);
    }

}
