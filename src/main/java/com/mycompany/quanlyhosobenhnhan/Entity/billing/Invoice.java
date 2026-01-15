package com.mycompany.quanlyhosobenhnhan.Entity.billing;

import java.math.BigDecimal;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.Entity.enums.InvoiceStatus;

public class Invoice extends BaseEntity {

    private int recordId;

    private BigDecimal serviceTotal;
    private BigDecimal medicineTotal;
    private BigDecimal totalAmount;

    private InvoiceStatus paymentStatus;

    public Invoice() {
    }

    // Getter & Setter
    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public BigDecimal getServiceTotal() {
        return serviceTotal;
    }

    public void setServiceTotal(BigDecimal serviceTotal) {
        this.serviceTotal = serviceTotal;
    }

    public BigDecimal getMedicineTotal() {
        return medicineTotal;
    }

    public void setMedicineTotal(BigDecimal medicineTotal) {
        this.medicineTotal = medicineTotal;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public InvoiceStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(InvoiceStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
