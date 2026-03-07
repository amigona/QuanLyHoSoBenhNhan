package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.math.BigDecimal;

public class PrescriptionItem {
    private int id;
    private int prescriptionId;
    private int medicineId;
    private int quantity;
    private BigDecimal price;
    private String dosage;
    private String instruction;

    public PrescriptionItem() {
    }

    public PrescriptionItem(int id, int prescriptionId, int medicineId, int quantity, BigDecimal price,
            String dosage, String instruction) {
        this.id = id;
        this.prescriptionId = prescriptionId;
        this.medicineId = medicineId;
        this.quantity = quantity;
        this.price = price;
        this.dosage = dosage;
        this.instruction = instruction;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(int prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public int getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getInstruction() {
        return instruction;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }

    @Override
    public String toString() {
        return "PrescriptionItem{" +
                "id=" + id +
                ", prescriptionId=" + prescriptionId +
                ", medicineId=" + medicineId +
                ", quantity=" + quantity +
                ", price=" + price +
                ", dosage='" + dosage + '\'' +
                ", instruction='" + instruction + '\'' +
                '}';
    }
}
