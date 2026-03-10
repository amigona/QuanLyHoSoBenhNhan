package com.mycompany.quanlyhosobenhnhan.enums;

public enum UserStatus {

    ACTIVE(1),
    DISABLED(0);

    private final int value;

    UserStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static UserStatus fromValue(int value) {
        for (UserStatus s : UserStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}