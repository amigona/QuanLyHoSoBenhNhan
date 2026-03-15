package com.mycompany.quanlyhosobenhnhan.enums;

public enum BillingRecordStatus {

    UNPAID(0),
    PAID(1);

    private final int value;

    BillingRecordStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static BillingRecordStatus fromValue(int value) {
        for (BillingRecordStatus s : BillingRecordStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}