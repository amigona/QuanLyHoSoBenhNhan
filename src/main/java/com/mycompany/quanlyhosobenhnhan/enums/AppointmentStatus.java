package com.mycompany.quanlyhosobenhnhan.enums;

public enum AppointmentStatus {

    SCHEDULED(1), // đã tạo lịch hẹn
    COMPLETED(2), // bác sĩ đã đóng hồ sơ
    CANCELLED(3), // bệnh nhân hủy lịch hẹn
    EXPIRED(4); // quá thời hạn - bệnh nhân không tới

    private final int value;

    AppointmentStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static AppointmentStatus fromValue(int value) {
        for (AppointmentStatus s : AppointmentStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}