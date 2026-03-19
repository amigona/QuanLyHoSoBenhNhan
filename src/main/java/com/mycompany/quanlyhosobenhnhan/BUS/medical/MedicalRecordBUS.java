// package com.mycompany.quanlyhosobenhnhan.BUS.medical;

// import com.mycompany.quanlyhosobenhnhan.DAO.medical.DiseaseDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.medical.MedicalRecordDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.medical.MedicalRecordDiseaseDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.patient.AppointmentDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.patient.PatientDAO;
// import com.mycompany.quanlyhosobenhnhan.Entity.medical.Disease;
// import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;
// import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecordDisease;
// import com.mycompany.quanlyhosobenhnhan.Entity.patient.Appointment;
// import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
// import com.mycompany.quanlyhosobenhnhan.BUS.patient.AppointmentBUS.AppointmentDisplayData;
// import com.mycompany.quanlyhosobenhnhan.enums.AppointmentStatus;
// import com.mycompany.quanlyhosobenhnhan.enums.MedicalRecordStatus;

// import java.time.LocalDateTime;
// import java.util.ArrayList;
// import java.util.List;

// public class MedicalRecordBUS {

//     // Khởi tạo các DAO cần thiết
//     private final MedicalRecordDAO medicalRecordDAO = new MedicalRecordDAO();
//     private final AppointmentDAO appointmentDAO = new AppointmentDAO();
//     private final DiseaseDAO diseaseDAO = new DiseaseDAO();
//     private final MedicalRecordDiseaseDAO medicalRecordDiseaseDAO = new MedicalRecordDiseaseDAO();
//     private final PatientDAO patientDAO = new PatientDAO();

//     // ========================================================================
//     // 1. NHÓM HÀM LẤY DỮ LIỆU (READ)
//     // ========================================================================

//     /**
//      * Lấy danh sách các lịch hẹn đang chờ khám trong ngày (Trạng thái ACCEPTED hoặc CHECKED_IN)
//      * Để hiển thị lên danh sách chờ của bác sĩ.
//      */
//     public List<AppointmentDisplayData> getWaitingAppointments(int doctorId) {
//         // Lấy các lịch hẹn trong tương lai có trạng thái SCHEDULED
//         List<Appointment> apps = appointmentDAO.findUpcomingByDoctorId(doctorId);
//         List<AppointmentDisplayData> displayList = new ArrayList<>();
//         for (Appointment app : apps) {
//             Patient p = patientDAO.findById(app.getPatientId());
//             String pName = (p != null) ? p.getFullName() : "Không rõ (ID: " + app.getPatientId() + ")";
//             displayList.add(new AppointmentDisplayData(
//                     app.getId(), pName, app.getDoctorId(), 
//                     app.getAppointmentTime(), app.getStatus(), app.getReason()
//             ));
//         }
//         return displayList;
//     }

//     /**
//      * Lấy hồ sơ bệnh án chi tiết theo ID
//      */
//     public MedicalRecord getRecordById(int recordId) {
//         return medicalRecordDAO.findById(recordId);
//     }

//     /**
//      * Lấy lịch sử khám bệnh của một bệnh nhân
//      */
//     public List<MedicalRecord> getPatientHistory(int patientId) {
//         return medicalRecordDAO.findByPatientId(patientId);
//     }

//     /**
//      * Lấy thông tin chi tiết bệnh nhân từ ID của lịch hẹn
//      */
//     public Patient getPatientByAppointmentId(int appointmentId) {
//         Appointment app = appointmentDAO.findById(appointmentId);
//         if (app != null) {
//             return patientDAO.findById(app.getPatientId());
//         }
//         return null;
//     }

//     public AppointmentDisplayData getAppointmentDisplayData(int appointmentId) {
//         Appointment app = appointmentDAO.findById(appointmentId);
//         if (app != null) {
//             Patient p = patientDAO.findById(app.getPatientId());
//             String pName = (p != null) ? p.getFullName() : "Không rõ (ID: " + app.getPatientId() + ")";
//             return new AppointmentDisplayData(app.getId(), pName, app.getDoctorId(), app.getAppointmentTime(), app.getStatus(), app.getReason());
//         }
//         return null;
//     }

//     // ========================================================================
//     // NHÓM HÀM CRUD CƠ BẢN (BASIC)
//     // ========================================================================

//     public List<MedicalRecord> getAllRecords() {
//         return medicalRecordDAO.findAll();
//     }

//     public Integer insertRecord(MedicalRecord record) {
//         // Ràng buộc: Mỗi lịch hẹn chỉ được phép tạo 1 hồ sơ bệnh án
//         MedicalRecord existing = medicalRecordDAO.findByAppointmentId(record.getAppointmentId());
//         if (existing != null) {
//             throw new IllegalStateException("Lịch hẹn này đã có hồ sơ! Vui lòng chọn 'Sửa' thay vì 'Thêm', hoặc chọn lịch hẹn khác.");
//         }
        
//         record.setVisitDate(LocalDateTime.now());
//         Long id = medicalRecordDAO.insertAndReturnId(record);
//         return id != null ? id.intValue() : null;
//     }

//     public boolean updateRecord(MedicalRecord record) {
//         return medicalRecordDAO.update(record);
//     }

//     public boolean saveRecordDiseases(int recordId, List<MedicalRecordDisease> diseases) {
//         medicalRecordDiseaseDAO.deleteByMedicalRecordId(recordId); // Xóa cũ
//         boolean success = true;
//         for (MedicalRecordDisease mrd : diseases) { // Lưu mới
//             mrd.setMedicalRecordId(recordId);
//             if (!medicalRecordDiseaseDAO.insert(mrd)) {
//                 success = false;
//             }
//         }
//         return success;
//     }

//     public boolean deleteRecord(int recordId) {
//         return medicalRecordDAO.deleteById(recordId);
//     }

//     // ========================================================================
//     // 2. NHÓM HÀM QUY TRÌNH KHÁM (WORKFLOW)
//     // ========================================================================

//     /**
//      * Bắt đầu ca khám:
//      * 1. Kiểm tra lịch hẹn có hợp lệ không.
//      * 2. Tạo một bản ghi MedicalRecord mới với trạng thái IN_PROGRESS.
//      * 3. Trả về đối tượng MedicalRecord vừa tạo.
//      */
//     public MedicalRecord startExamination(int appointmentId) {
//         Appointment app = appointmentDAO.findById(appointmentId);

//         // === VALIDATION LOGIC ===
//         if (app == null) {
//             throw new IllegalArgumentException("Lịch hẹn không tồn tại.");
//         }
//         if (app.getStatus() != AppointmentStatus.SCHEDULED) {
//             throw new IllegalStateException("Chỉ có thể bắt đầu khám cho lịch hẹn ở trạng thái 'Đã lên lịch'.");
//         }

//         // === CREATE NEW RECORD ===
//         MedicalRecord record = new MedicalRecord();
//         record.setAppointmentId(appointmentId);
//         record.setPatientId(app.getPatientId());
//         record.setDoctorId(app.getDoctorId());
//         record.setVisitDate(LocalDateTime.now());
//         record.setStatus(MedicalRecordStatus.IN_PROGRESS); // Trạng thái mặc định khi bắt đầu

//         // Lưu vào DB và lấy lại ID vừa tạo
//         Long newRecordId = medicalRecordDAO.insertAndReturnId(record);
//         if (newRecordId == null) {
//             throw new RuntimeException("Không thể tạo hồ sơ bệnh án trong cơ sở dữ liệu. Có thể lịch hẹn này đã có hồ sơ.");
//         }
//         record.setId(newRecordId.intValue());
//         return record;
//     }

//     /**
//      * Cập nhật thông tin khám (Triệu chứng, Chẩn đoán) trong quá trình khám
//      */
//     public boolean saveExaminationDetails(MedicalRecord record) {
//         if (record == null || record.getId() == 0) return false;
//         return medicalRecordDAO.update(record);
//     }

//     /**
//      * Hoàn tất ca khám:
//      * 1. Cập nhật trạng thái hồ sơ thành COMPLETED.
//      * 2. Cập nhật trạng thái lịch hẹn thành COMPLETED.
//      */
//     public String completeExamination(int recordId) {
//         MedicalRecord record = medicalRecordDAO.findById(recordId);
//         if (record == null) return "Hồ sơ không tồn tại.";
//         if (record.getStatus() != MedicalRecordStatus.IN_PROGRESS) {
//             return "Chỉ có thể hoàn tất hồ sơ đang ở trạng thái 'Đang khám'.";
//         }

//         // Update Record Status
//         boolean updateRecord = medicalRecordDAO.updateStatus(recordId, MedicalRecordStatus.COMPLETED);

//         // Update Appointment Status
//         boolean updateApp = appointmentDAO.updateStatus(record.getAppointmentId(), AppointmentStatus.COMPLETED);

//         if (updateRecord && updateApp) return null; // Success
//         return "Lỗi khi cập nhật trạng thái hoàn tất.";
//     }

//     // ========================================================================
//     // 3. NHÓM HÀM CHẨN ĐOÁN BỆNH (DISEASE)
//     // ========================================================================

//     public List<Disease> searchDiseases(String keyword) {
//         return diseaseDAO.searchByName(keyword);
//     }

//     public boolean addDiseaseToRecord(int recordId, int diseaseId, String note) {
//         MedicalRecord record = medicalRecordDAO.findById(recordId);
//         if (record == null || record.getStatus() != MedicalRecordStatus.IN_PROGRESS) {
//             return false;
//         }
//         MedicalRecordDisease mrd = new MedicalRecordDisease(recordId, diseaseId, note);
//         return medicalRecordDiseaseDAO.insert(mrd);
//     }

//     public boolean removeDiseaseFromRecord(int recordId, int diseaseId) {
//         MedicalRecord record = medicalRecordDAO.findById(recordId);
//         if (record == null || record.getStatus() != MedicalRecordStatus.IN_PROGRESS) {
//             return false;
//         }
//         return medicalRecordDiseaseDAO.deleteByRecordAndDiseaseId(recordId, diseaseId);
//     }

//     public List<MedicalRecordDisease> getDiagnosedDiseases(int recordId) {
//         return medicalRecordDiseaseDAO.findByMedicalRecordId(recordId);
//     }

//     public Disease getDiseaseById(int diseaseId) {
//         return diseaseDAO.findById(diseaseId);
//     }
// }