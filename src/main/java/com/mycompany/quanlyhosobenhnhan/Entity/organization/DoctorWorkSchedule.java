package com.mycompany.quanlyhosobenhnhan.Entity.organization;

import java.time.LocalDate;

import com.mycompany.quanlyhosobenhnhan.Entity.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.enums.WorkShift;

public class DoctorWorkSchedule extends BaseEntity {
    private int doctorId;
    private LocalDate workDate;
    private WorkShift shift;
    private boolean available;

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    public void setWorkDate(LocalDate workDate) {
        this.workDate = workDate;
    }

    public WorkShift getShift() {
        return shift;
    }

    public void setShift(WorkShift shift) {
        this.shift = shift;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
