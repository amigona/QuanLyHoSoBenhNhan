package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.math.BigDecimal;

public class InvoiceItem {
    private int invoiceId;
    private int medicineId;
    private int quantity;
    private BigDecimal price;

    public InvoiceItem() {
    }

    public InvoiceItem(int invoiceId, int medicineId, int quantity, BigDecimal price) {
        this.invoiceId = invoiceId;
        this.medicineId = medicineId;
        this.quantity = quantity;
        this.price = price;
    }

    public int getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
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

    @Override
    public String toString() {
        return "InvoiceItem{" +
                "invoiceId=" + invoiceId +
                ", medicineId=" + medicineId +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }
}
