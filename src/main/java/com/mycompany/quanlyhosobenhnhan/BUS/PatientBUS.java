/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

/**
 *
 * @author HOANG DUY
 */

import java.time.LocalDate;
import java.util.List;
import com.company.quanlyhosobenhnhan.DAO.PatientDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.enums.PatientStatus;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;

public class PatientBUS {

    private final PatientDAO patientDAO;

    public PatientBUS() {
        this.patientDAO = new PatientDAO();
    }

    public List<Patient> getAllPatients() {
        return patientDAO.findAll();
    }

    public Patient getPatientById(int id) {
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
        patient.markUpdated();
        return patientDAO.update(patient);
    }
    
    public boolean deletePatient(int id) {
        if (id <= 0) {
            return false;
        }
        return patientDAO.deleteById(id);
    }
    
    public List<Patient> findPatientByName(String name) {
        return patientDAO.findByName(name);
    }

    private boolean validatePatient(Patient patient) {
        if (patient.getPatientName() == null || patient.getPatientName().isBlank()) {
            return false;
        }
        if (patient.getDateOfBirth() == null
                || patient.getDateOfBirth().isAfter(LocalDate.now())) {
            return false;
        }
        if (patient.getPhone() == null || patient.getPhone().length() < 8) {
            return false;
        }
        if (patient.getStatus() == null) {
            patient.setStatus(PatientStatus.ACTIVE);
        }
        return true;
    }
}

