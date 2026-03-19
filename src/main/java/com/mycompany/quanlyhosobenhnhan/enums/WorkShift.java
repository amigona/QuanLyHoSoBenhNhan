package com.mycompany.quanlyhosobenhnhan.enums;

import java.time.LocalTime;

public enum WorkShift {
    MORNING("Sáng", LocalTime.of(8, 0)),
    AFTERNOON("Chiều", LocalTime.of(13, 30));

    private final String displayName;
    private final LocalTime startTime;

    WorkShift(String displayName, LocalTime startTime) {
        this.displayName = displayName;
        this.startTime = startTime;
    }

    public String getDisplayName() {
        return displayName;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getSlotTime(int slotNumber) {
        int safeSlot = Math.max(1, slotNumber);
        return startTime.plusMinutes((safeSlot - 1L) * 45L);
    }

    public static WorkShift fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (WorkShift shift : values()) {
            if (shift.name().equalsIgnoreCase(value)) {
                return shift;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
