package com.mycompany.quanlyhosobenhnhan.enums;

public enum InvoiceItemStatus {
    PENDING(0),
    COMPLETED(1);

    private final int value;

    InvoiceItemStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static InvoiceItemStatus fromValue(int value) {
        for (InvoiceItemStatus status : InvoiceItemStatus.values()) {
            if (status.value == value) {
                return status;
            }
        }
        return null;
    }
}
