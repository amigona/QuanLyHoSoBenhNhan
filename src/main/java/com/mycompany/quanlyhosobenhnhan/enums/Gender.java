package com.mycompany.quanlyhosobenhnhan.enums;

public enum Gender {

    MALE(0, "Nam"),
    FEMALE(1, "Nữ");

    private final int value;
    private final String label;

    Gender(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public int getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }

    public static Gender fromValue(int value) {
        for (Gender gender : Gender.values()) {
            if (gender.value == value) {
                return gender;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return label;
    }
}
