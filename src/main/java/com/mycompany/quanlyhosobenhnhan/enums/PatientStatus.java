package com.mycompany.quanlyhosobenhnhan.enums;

public enum PatientStatus {

    ACTIVE(1),
    INACTIVE(0);

    private final int value;

    PatientStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static PatientStatus fromValue(int value) {
        for (PatientStatus s : PatientStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}