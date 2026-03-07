package com.mycompany.quanlyhosobenhnhan.Entity.medical;

public class DiseaseSymptom {
    private int diseaseId;
    private int symptomId;

    public DiseaseSymptom() {
    }

    public DiseaseSymptom(int diseaseId, int symptomId) {
        this.diseaseId = diseaseId;
        this.symptomId = symptomId;
    }

    public int getDiseaseId() {
        return diseaseId;
    }

    public void setDiseaseId(int diseaseId) {
        this.diseaseId = diseaseId;
    }

    public int getSymptomId() {
        return symptomId;
    }

    public void setSymptomId(int symptomId) {
        this.symptomId = symptomId;
    }

    @Override
    public String toString() {
        return "DiseaseSymptom{" +
                "diseaseId=" + diseaseId +
                ", symptomId=" + symptomId +
                '}';
    }
}
