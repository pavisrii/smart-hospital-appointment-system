
package com.hospital.appointment_system.controller;

import com.hospital.appointment_system.entity.medicalreport;
import com.hospital.appointment_system.service.medicalreportservice;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-reports")
@CrossOrigin(origins = "*")
public class medicalreportcontroller {

    private final medicalreportservice medicalReportService;

    public medicalreportcontroller(
            medicalreportservice medicalReportService) {
        this.medicalReportService = medicalReportService;
    }

    // Get all reports for a patient
    @GetMapping("/patient/{patientId}")
    public List<medicalreport> getPatientReports(
            @PathVariable Long patientId) {

        return medicalReportService.getReportsByPatientId(patientId);
    }

    // Add one medical report
    @PostMapping
    public medicalreport addReport(
            @RequestBody medicalreport report) {

        return medicalReportService.saveReport(report);
    }

    // Add multiple medical reports
    @PostMapping("/bulk")
    public List<medicalreport> addMultipleReports(
            @RequestBody List<medicalreport> reports) {

        return medicalReportService.saveAllReports(reports);
    }

    // Update report status
    @PutMapping("/{reportId}/status")
    public medicalreport updateReportStatus(
            @PathVariable Long reportId,
            @RequestParam String status) {

        return medicalReportService.updateReportStatus(
                reportId, status);
    }
}
