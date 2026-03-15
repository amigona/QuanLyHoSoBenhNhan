package com.mycompany.quanlyhosobenhnhan.Entity.medical;

public class MedicalRecordDiagnosis {
    private int id;
    private int medicalRecordId;
    private String diagnosis;

    public MedicalRecordDiagnosis() {
    }

    public MedicalRecordDiagnosis(int medicalRecordId, String diagnosis) {
        this.medicalRecordId = medicalRecordId;
        this.diagnosis = diagnosis;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setMedicalRecordId(int medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
}