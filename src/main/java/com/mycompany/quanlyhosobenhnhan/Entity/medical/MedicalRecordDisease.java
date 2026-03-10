package com.mycompany.quanlyhosobenhnhan.Entity.medical;

public class MedicalRecordDisease {
    private int id;
    private int medicalRecordId;
    private int diseaseId;
    private String note;

    public MedicalRecordDisease() {
    }

    public MedicalRecordDisease(int medicalRecordId, int diseaseId, String note) {
        this.medicalRecordId = medicalRecordId;
        this.diseaseId = diseaseId;
        this.note = note;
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

    public int getDiseaseId() {
        return diseaseId;
    }

    public void setDiseaseId(int diseaseId) {
        this.diseaseId = diseaseId;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}