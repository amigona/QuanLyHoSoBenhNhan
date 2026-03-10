package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import java.time.LocalDate;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.PatientDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;

public class PatientBUS {

    private final PatientDAO patientDAO;

    public PatientBUS() {
        this.patientDAO = new PatientDAO();
    }

    public List<Patient> getAllPatients() {
        return patientDAO.findAll();
    }

    public Patient getPatientById(int id) {

        if (id <= 0) {
            return null;
        }

        return patientDAO.findById(id);
    }

    public boolean addPatient(Patient patient) {

        if (!validatePatient(patient)) {
            return false;
        }

        return patientDAO.insert(patient);
    }

    public boolean updatePatient(Patient patient) {

        if (patient.getId() <= 0) {
            return false;
        }

        if (!validatePatient(patient)) {
            return false;
        }

        return patientDAO.update(patient);
    }

    public boolean deletePatient(int id) {

        if (id <= 0) {
            return false;
        }

        return patientDAO.deleteById(id);
    }

    public List<Patient> findPatientByName(String name) {

        if (name == null || name.isBlank()) {
            return List.of();
        }

        return patientDAO.findByName(name);
    }

    private boolean validatePatient(Patient patient) {

        if (patient == null) {
            return false;
        }

        if (patient.getFullName() == null || patient.getFullName().isBlank()) {
            return false;
        }

        if (patient.getDateOfBirth() == null
                || patient.getDateOfBirth().isAfter(LocalDate.now())) {
            return false;
        }

        if (patient.getEmail() == null || !patient.getEmail().contains("@")) {
            return false;
        }

        if (patient.getStatus() == null) {
            patient.setStatus(PatientStatus.ACTIVE);
        }

        return true;
    }
}