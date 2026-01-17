package com.mycompany.quanlyhosobenhnhan.Entity.patient;

import java.time.LocalDate;

import com.mycompany.quanlyhosobenhnhan.Entity.base.BaseEntity;
import com.mycompany.quanlyhosobenhnhan.Entity.enums.PatientStatus;

public class Patient extends BaseEntity {

    private String patientName;
    private LocalDate dateOfBirth;
    private String gender;
    private String phone;
    private String address;
    private PatientStatus status;

    // Getter & Setter
    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public PatientStatus getStatus() {
        return status;
    }

    public void setStatus(PatientStatus status) {
        this.status = status;
    }
}
