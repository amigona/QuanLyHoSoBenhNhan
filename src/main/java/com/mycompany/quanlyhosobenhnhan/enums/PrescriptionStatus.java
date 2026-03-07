package com.mycompany.quanlyhosobenhnhan.enums;

public enum PrescriptionStatus {

    WAITING_STOCK, // chưa đủ thuốc trong kho
    READY, // thuốc đã được giữ và sẵn sàng bán
    DISPENSED, // dược sĩ đã phát thuốc cho bệnh nhân
    CANCELLED, // toa thuốc đã bị hủy
    EXPIRED // toa thuốc đã hết hạn (quá 3 ngày)
}