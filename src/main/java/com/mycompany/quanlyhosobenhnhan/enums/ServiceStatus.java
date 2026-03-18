package com.mycompany.quanlyhosobenhnhan.enums;

public enum ServiceStatus {

    ACTIVE(1),
    DISCONTINUED(0);

    private final int value;

    ServiceStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static ServiceStatus fromValue(int value) {
        for (ServiceStatus status : ServiceStatus.values()) {
            if (status.value == value) {
                return status;
            }
        }
        return null;
    }
}
