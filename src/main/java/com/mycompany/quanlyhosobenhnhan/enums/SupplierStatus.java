package com.mycompany.quanlyhosobenhnhan.enums;

public enum SupplierStatus {
    ACTIVE(1),
    INACTIVE(0);

    private final int value;

    SupplierStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static SupplierStatus fromValue(int value) {
        for (SupplierStatus s : SupplierStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return ACTIVE;
    }
}
