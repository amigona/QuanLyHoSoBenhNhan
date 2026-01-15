package com.mycompany.quanlyhosobenhnhan.Entity.medical;

public class MedicalRecordDisease {

    private int recordId;
    private int diseaseId;
    private String note;

    public MedicalRecordDisease() {
    }

    // Getter & Setter
    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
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
