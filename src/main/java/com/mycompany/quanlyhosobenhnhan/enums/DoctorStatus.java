package com.mycompany.quanlyhosobenhnhan.enums;

public enum DoctorStatus {

    ACTIVE(1),
    INACTIVE(0);

    private final int value;

    DoctorStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static DoctorStatus fromValue(int value) {
        for (DoctorStatus s : DoctorStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}