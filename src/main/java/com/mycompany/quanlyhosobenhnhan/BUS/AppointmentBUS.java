/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

/**
 *
 * @author HOANG DUY
 */
import java.time.LocalDateTime;
import java.util.List;
import com.mycompany.quanlyhosobenhnhan.DAO.AppointmentDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.enums.AppointmentStatus;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;

public class AppointmentBUS {
    private final AppointmentDAO appointmentDAO;
    
    public AppointmentBUS(){
        this.appointmentDAO = new AppointmentDAO();
    }
    
    public List<Appointment> getAllAppointments(){
        return appointmentDAO.findAll();
    }
    
    public Appointment getAppointmentById(int id){
        return appointmentDAO.findById(id);
    }
    
    public boolean addAppointment(Appointment appointment){
        if (!validateAppointment(appointment)){
            return false;
        }
        return appointmentDAO.insert(appointment);
    }
    
    public boolean updateAppointment (Appointment appointment){
        if (appointment.getId()<=0) {
            return false;
        }
        if (!validateAppointment(appointment)){
            return false;
        }
        appointment.markUpdated();
        return appointmentDAO.update(appointment);
    }
    
    public boolean deleteAppointment (int id){
        if (id<=0){
            return false;
        }
        return appointmentDAO.deleteById(id);
    }
    
    public boolean confirmAppointment(int id) {

        Appointment appointment = appointmentDAO.findById(id);

        if (appointment == null) {
            return false;
        }

        appointment.setStatus(AppointmentStatus.ACCEPTED);
        appointment.setConfirmedTime(LocalDateTime.now());
        appointment.markUpdated();

        return appointmentDAO.update(appointment);
    }
    
    public boolean rejectAppointment(int id) {

        Appointment appointment = appointmentDAO.findById(id);

        if (appointment == null) {
            return false;
        }

        appointment.setStatus(AppointmentStatus.REJECTED);
        appointment.markUpdated();

        return appointmentDAO.update(appointment);
    }
    
    private boolean validateAppointment(Appointment appointment){
        if (appointment == null){
            return false;
        }
        if (appointment.getDoctorId() <= 0){
            return false;
        }
        
        return true;
    }
}
