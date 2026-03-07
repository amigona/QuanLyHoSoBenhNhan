package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ImportReceiptDetail {
    private int id;
    private int importReceiptId;
    private int medicineId;
    private String batchNumber;
    private LocalDate expiryDate;
    private int quantity;
    private BigDecimal importPrice;

    public ImportReceiptDetail() {
    }

    public ImportReceiptDetail(int id, int importReceiptId, int medicineId, String batchNumber, LocalDate expiryDate,
            int quantity, BigDecimal importPrice) {
        this.id = id;
        this.importReceiptId = importReceiptId;
        this.medicineId = medicineId;
        this.batchNumber = batchNumber;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
        this.importPrice = importPrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getImportReceiptId() {
        return importReceiptId;
    }

    public void setImportReceiptId(int importReceiptId) {
        this.importReceiptId = importReceiptId;
    }

    public int getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getImportPrice() {
        return importPrice;
    }

    public void setImportPrice(BigDecimal importPrice) {
        this.importPrice = importPrice;
    }

    @Override
    public String toString() {
        return "ImportReceiptDetail{" +
                "id=" + id +
                ", importReceiptId=" + importReceiptId +
                ", medicineId=" + medicineId +
                ", batchNumber='" + batchNumber + '\'' +
                ", expiryDate=" + expiryDate +
                ", quantity=" + quantity +
                ", importPrice=" + importPrice +
                '}';
    }
}
