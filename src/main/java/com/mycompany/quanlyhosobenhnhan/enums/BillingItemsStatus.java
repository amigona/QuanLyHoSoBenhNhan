package com.mycompany.quanlyhosobenhnhan.enums;

public enum BillingItemsStatus {

    PENDING(0), // chờ thực hiện
    COMPLETED(1); // đã thực hiện xong

    private final int value;

    BillingItemsStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static BillingItemsStatus fromValue(int value) {
        for (BillingItemsStatus s : BillingItemsStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}