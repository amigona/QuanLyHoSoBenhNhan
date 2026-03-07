package com.mycompany.quanlyhosobenhnhan.enums;

public enum AppointmentStatus {
    
    SCHEDULED, // đã tạo lịch hẹn
    IN_PROGRESS, // bệnh nhân đã tới khám
    COMPLETED, // bác sĩ đã đóng hồ sơ
    EXPIRED // quá thời hạn - bệnh nhân không tới
}