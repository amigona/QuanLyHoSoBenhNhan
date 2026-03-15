package com.mycompany.quanlyhosobenhnhan.BUS.patient;

import com.mycompany.quanlyhosobenhnhan.DAO.patient.PatientDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import java.util.List;

public class PatientBUS {

    private final PatientDAO patientDAO = new PatientDAO();

    public List<Patient> getAllPatients() {
        return patientDAO.findAll();
    }

    public Patient getPatientById(int id) {
        return patientDAO.findById(id);
    }

    public boolean addPatient(Patient patient) {
        return patientDAO.insert(patient);
    }

    public boolean updatePatient(Patient patient) {
        return patientDAO.update(patient);
    }

    public boolean deletePatient(int id) {
        return patientDAO.deleteById(id);
    }
}
