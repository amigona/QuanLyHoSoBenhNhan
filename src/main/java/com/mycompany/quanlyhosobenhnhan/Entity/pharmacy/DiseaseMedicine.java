package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

public class DiseaseMedicine {
    private String diseaseName;
    private int medicineId;

    public DiseaseMedicine() {
    }

    public DiseaseMedicine(String diseaseName, int medicineId) {
        this.diseaseName = diseaseName;
        this.medicineId = medicineId;
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public void setDiseaseName(String diseaseName) {
        this.diseaseName = diseaseName;
    }

    public int getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    @Override
    public String toString() {
        return "DiseaseMedicine{" +
                "diseaseName='" + diseaseName + '\'' +
                ", medicineId=" + medicineId +
                '}';
    }
}
