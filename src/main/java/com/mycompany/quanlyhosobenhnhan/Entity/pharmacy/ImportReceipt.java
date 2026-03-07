package com.mycompany.quanlyhosobenhnhan.Entity.pharmacy;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ImportReceipt {
    private int id;
    private int supplierId;
    private LocalDate importDate;
    private LocalDateTime createdAt;

    public ImportReceipt() {
    }

    public ImportReceipt(int supplierId, LocalDate importDate) {
        this.supplierId = supplierId;
        this.importDate = importDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public LocalDate getImportDate() {
        return importDate;
    }

    public void setImportDate(LocalDate importDate) {
        this.importDate = importDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "ImportReceipt{" +
                "id=" + id +
                ", supplierId=" + supplierId +
                ", importDate=" + importDate +
                ", createdAt=" + createdAt +
                '}';
    }
}
