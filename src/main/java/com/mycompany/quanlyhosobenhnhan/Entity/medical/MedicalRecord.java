package com.mycompany.quanlyhosobenhnhan.Entity.medical;

import java.time.LocalDateTime;

import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.enums.MedicalRecordStatus;

public class MedicalRecord extends BaseEntity {
    private int patientId;
    private int doctorId;
    private int appointmentId;
    private LocalDateTime visitDate;
    private String symptomsNote;
    private String diagnosisNote;
    private MedicalRecordStatus status;

    public MedicalRecord() {
    }

    // Các getter và setter

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public LocalDateTime getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(LocalDateTime visitDate) {
        this.visitDate = visitDate;
    }

    public String getSymptomsNote() {
        return symptomsNote;
    }

    public void setSymptomsNote(String symptomsNote) {
        this.symptomsNote = symptomsNote;
    }

    public String getDiagnosisNote() {
        return diagnosisNote;
    }

    public void setDiagnosisNote(String diagnosisNote) {
        this.diagnosisNote = diagnosisNote;
    }

    public MedicalRecordStatus getStatus() {
        return status;
    }

    public void setStatus(MedicalRecordStatus status) {
        this.status = status;
    }
}
