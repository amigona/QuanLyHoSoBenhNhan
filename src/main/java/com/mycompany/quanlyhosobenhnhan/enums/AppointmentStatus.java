package com.mycompany.quanlyhosobenhnhan.enums;

public enum AppointmentStatus {
    // values stored in database
    SCHEDULED,
    COMPLETED,
    CANCELLED,
    // legacy/other states (unused in current schema but kept for compatibility)
    PENDING,
    ACCEPTED,
    REJECTED,
    RESCHEDULED
}
