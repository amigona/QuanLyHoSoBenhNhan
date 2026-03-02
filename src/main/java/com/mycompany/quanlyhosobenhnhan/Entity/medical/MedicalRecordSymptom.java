package com.mycompany.quanlyhosobenhnhan.Entity.medical;

public class MedicalRecordSymptom {
    private int medicalRecordId;
    private int symptomId;

    public MedicalRecordSymptom() {
    }

    public int getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setMedicalRecordId(int medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public int getSymptomId() {
        return symptomId;
    }

    public void setSymptomId(int symptomId) {
        this.symptomId = symptomId;
    }
}
