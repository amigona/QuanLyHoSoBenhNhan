package com.mycompany.quanlyhosobenhnhan.enums;

public enum InvoiceStatus {
    UNPAID(0),
    PAID(1);

    private final int value;

    InvoiceStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static InvoiceStatus fromValue(int value) {
        for (InvoiceStatus status : InvoiceStatus.values()) {
            if (status.value == value) {
                return status;
            }
        }
        return null;
    }
}
