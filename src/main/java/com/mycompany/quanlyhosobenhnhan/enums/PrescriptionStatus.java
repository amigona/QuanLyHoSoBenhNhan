package com.mycompany.quanlyhosobenhnhan.enums;

public enum PrescriptionStatus {

    WAITING_STOCK(0), // chưa đủ thuốc trong kho
    READY(1), // thuốc đã được giữ và sẵn sàng bán
    DISPENSED(2), // dược sĩ đã phát thuốc cho bệnh nhân
    CANCELLED(3), // toa thuốc đã bị hủy
    EXPIRED(4); // toa thuốc đã hết hạn (quá 3 ngày)

    private final int value;

    PrescriptionStatus(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static PrescriptionStatus fromValue(int value) {
        for (PrescriptionStatus s : PrescriptionStatus.values()) {
            if (s.value == value) {
                return s;
            }
        }
        return null;
    }
}