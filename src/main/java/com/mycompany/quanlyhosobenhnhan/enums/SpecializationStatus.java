package com.mycompany.quanlyhosobenhnhan.enums;

public enum SpecializationStatus {

    ACTIVE(1),
    INACTIVE(0);

    private final int value;

    SpecializationStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static SpecializationStatus fromValue(int value) {
        for (SpecializationStatus s : SpecializationStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}