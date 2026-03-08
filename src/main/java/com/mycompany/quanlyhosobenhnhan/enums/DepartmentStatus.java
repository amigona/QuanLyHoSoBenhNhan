package com.mycompany.quanlyhosobenhnhan.enums;

public enum DepartmentStatus {

    ACTIVE(1),
    INACTIVE(0);

    private final int value;

    DepartmentStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static DepartmentStatus fromValue(int value) {
        for (DepartmentStatus s : DepartmentStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}