package com.mycompany.quanlyhosobenhnhan.Entity.medical;

public class MedicalRecordSymptom {
    private int id;
    private int medicalRecordId;
    private String symptom;

    public MedicalRecordSymptom() {
    }

    public MedicalRecordSymptom(int medicalRecordId, String symptom) {
        this.medicalRecordId = medicalRecordId;
        this.symptom = symptom;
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

    public String getSymptom() {
        return symptom;
    }

    public void setSymptom(String symptom) {
        this.symptom = symptom;
    }
}
