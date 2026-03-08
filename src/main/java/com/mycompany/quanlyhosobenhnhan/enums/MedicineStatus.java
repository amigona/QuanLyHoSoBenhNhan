package com.mycompany.quanlyhosobenhnhan.enums;

public enum MedicineStatus {

    ACTIVE(1),
    DISCONTINUED(0);

    private final int value;

    MedicineStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static MedicineStatus fromValue(int value) {
        for (MedicineStatus s : MedicineStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}