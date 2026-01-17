package com.mycompany.quanlyhosobenhnhan;

import java.time.LocalDate;

import com.mycompany.infrastructure.DatabaseInitializer;
import com.mycompany.quanlyhosobenhnhan.DAO.PatientDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.enums.PatientStatus;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;

public class TestPatientDAO {

    public static void main(String[] args) {
        DatabaseInitializer.init();

        PatientDAO dao = new PatientDAO();

        Patient p = new Patient();
        p.setPatientName("Nguyen Van A");
        p.setGender("MALE");
        p.setDateOfBirth(LocalDate.of(2000, 1, 1));
        p.setPhone("0123456789");
        p.setAddress("Ha Noi");
        p.setStatus(PatientStatus.ACTIVE);

        System.out.println("Insert: " + dao.insert(p));

        dao.findAll().forEach(
                pt -> System.out.println(pt.getId() + " - " + pt.getPatientName()));
    }
}
