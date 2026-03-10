package com.mycompany.quanlyhosobenhnhan.enums;

public enum MedicalRecordStatus {

    CREATED(1),      // Vừa tạo
    IN_PROGRESS(2),  // Đang khám
    COMPLETED(3),    // Đã hoàn thành
    CANCELLED(4);    // Đã hủy

    private final int value;

    MedicalRecordStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static MedicalRecordStatus fromValue(int value) {
        for (MedicalRecordStatus s : MedicalRecordStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}