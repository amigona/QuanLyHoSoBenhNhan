package com.mycompany.quanlyhosobenhnhan.util;

import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;
import com.mycompany.quanlyhosobenhnhan.enums.PatientStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MockDataGenerator {

    public static List<Appointment> getDummyAppointments() {
        List<Appointment> list = new ArrayList<>();
        
        Appointment a1 = new Appointment();
        a1.setId(101);
        a1.setPatientId(201);
        a1.setDoctorId(1);
        a1.setAppointmentTime(LocalDateTime.now().withHour(8).withMinute(30));
        a1.setStatus(AppointmentStatus.SCHEDULED);
        a1.setReason("Đau đầu, chóng mặt thường xuyên");
        list.add(a1);

        Appointment a2 = new Appointment();
        a2.setId(102);
        a2.setPatientId(202);
        a2.setDoctorId(1);
        a2.setAppointmentTime(LocalDateTime.now().withHour(9).withMinute(15));
        a2.setStatus(AppointmentStatus.SCHEDULED);
        a2.setReason("Tái khám tiểu đường");
        list.add(a2);

        return list;
    }

    public static Patient getDummyPatient(int id) {
        Patient p = new Patient();
        p.setId(id);
        p.setStatus(PatientStatus.ACTIVE);
        
        if (id == 201) {
            p.setFullName("Nguyễn Văn A (Demo)");
            p.setDateOfBirth(LocalDate.of(1990, 5, 15));
            p.setGender(1); // Nam
        } else {
            p.setFullName("Trần Thị B (Demo)");
            p.setDateOfBirth(LocalDate.of(1985, 10, 20));
            p.setGender(0); // Nữ
        }
        return p;
    }
}