
package com.hospital.appointment_system.service;

import com.hospital.appointment_system.entity.medicalreport;
import com.hospital.appointment_system.repository.medicalreportrepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Service
public class medicalreportservice {

    private final medicalreportrepository medicalReportRepository;

    public medicalreportservice(
            medicalreportrepository medicalReportRepository) {
        this.medicalReportRepository = medicalReportRepository;
    }

    @Transactional
    public List<medicalreport> getReportsByPatientId(Long patientId) {

        List<medicalreport> reports =
                medicalReportRepository.findByPatientId(patientId);

        LocalDate today = LocalDate.now(ZoneId.of("Asia/Kolkata"));

        for (medicalreport report : reports) {

            if ("PROCESSING".equalsIgnoreCase(report.getStatus())
                    && report.getReadyDate() != null
                    && !report.getReadyDate().isAfter(today)) {

                report.setStatus("READY_FOR_COLLECTION");
            }
        }

        return medicalReportRepository.saveAll(reports);
    }

    public medicalreport saveReport(medicalreport report) {
        return medicalReportRepository.save(report);
    }

    public List<medicalreport> saveAllReports(
            List<medicalreport> reports) {
        return medicalReportRepository.saveAll(reports);
    }

    public medicalreport updateReportStatus(Long reportId, String status) {

        medicalreport report = medicalReportRepository.findById(reportId)
                .orElseThrow(() ->
                        new RuntimeException("Medical report not found"));

        report.setStatus(status);

        return medicalReportRepository.save(report);
    }
}
