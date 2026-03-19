package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.UserDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.medical.MedicalRecordDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.organization.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.patient.PatientDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.MedicineBatchDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.MedicineDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.PrescriptionDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.PrescriptionItemDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.MedicineDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.MedicineBatch;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Prescription;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.PrescriptionItem;
import com.mycompany.quanlyhosobenhnhan.enums.PrescriptionStatus;
import com.mycompany.quanlyhosobenhnhan.util.DBConnection;
import com.mycompany.quanlyhosobenhnhan.util.SearchUtil;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class PrescriptionBUS {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final PrescriptionDAO prescriptionDAO = new PrescriptionDAO();
    private final PrescriptionItemDAO prescriptionItemDAO = new PrescriptionItemDAO();
    private final MedicalRecordDAO medicalRecordDAO = new MedicalRecordDAO();
    private final PatientDAO patientDAO = new PatientDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();
    private final UserDAO userDAO = new UserDAO();
    private final MedicineDAO medicineDAO = new MedicineDAO();
    private final MedicineBatchDAO medicineBatchDAO = new MedicineBatchDAO();

    public List<PrescriptionDisplayData> getAllPrescriptions() {
        return buildDisplayData(prescriptionDAO.findAll());
    }

    public List<PrescriptionDisplayData> searchPrescriptions(String keyword, PrescriptionStatus status) {
        return SearchUtil.filterPrescriptionTable(getAllPrescriptions(), keyword, status);
    }

    public PrescriptionDetailData getPrescriptionDetail(int prescriptionId) {
        Prescription prescription = prescriptionDAO.findById(prescriptionId);
        if (prescription == null) {
            return null;
        }

        MedicalRecord medicalRecord = medicalRecordDAO.findById(prescription.getMedicalRecordId());
        if (medicalRecord == null) {
            return null;
        }

        Patient patient = patientDAO.findById(medicalRecord.getPatientId());
        Doctor doctor = doctorDAO.findById(medicalRecord.getDoctorId());
        User doctorUser = doctor != null ? userDAO.findById(doctor.getUserId()) : null;

        List<PrescriptionItemDisplayData> items = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        boolean enoughStock = true;
        int totalPrescribed = 0;
        List<MedicineDTO> medicines = medicineDAO.findAllDTO();

        for (PrescriptionItem item : prescriptionItemDAO.findByPrescriptionId(prescriptionId)) {
            MedicineDTO medicine = medicines.stream()
                    .filter(dto -> dto.getId() == item.getMedicineId())
                    .findFirst()
                    .orElse(null);
            int availableQuantity = getAvailableQuantity(item.getMedicineId());
            BigDecimal lineTotal = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            if (availableQuantity < item.getQuantity()) {
                enoughStock = false;
            }
            totalAmount = totalAmount.add(lineTotal);
            totalPrescribed += item.getQuantity();
            items.add(new PrescriptionItemDisplayData(
                    item.getId(),
                    item.getMedicineId(),
                    medicine != null ? medicine.getMedicineName() : "Không xác định",
                    medicine != null ? medicine.getUnit() : "",
                    item.getQuantity(),
                    availableQuantity,
                    item.getPrice(),
                    lineTotal,
                    item.getDosage(),
                    item.getInstruction()));
        }

        items.sort(Comparator.comparing(PrescriptionItemDisplayData::getMedicineName));

        return new PrescriptionDetailData(
                prescription.getId(),
                prescription.getMedicalRecordId(),
                patient != null ? patient.getFullName() : "Không xác định",
                patient != null ? patient.getPhone() : "",
                doctorUser != null ? doctorUser.getFullName() : "Không xác định",
                formatDateTime(prescription.getCreatedAt()),
                formatDateTime(prescription.getExpiresAt()),
                prescription.getStatus(),
                enoughStock,
                totalPrescribed,
                totalAmount,
                items);
    }

    public void refreshStockStatus(int prescriptionId) throws ValidationException {
        Prescription prescription = prescriptionDAO.findById(prescriptionId);
        if (prescription == null) {
            throw new ValidationException("Không tìm thấy toa thuốc.");
        }
        if (prescription.getStatus() == PrescriptionStatus.DISPENSED
                || prescription.getStatus() == PrescriptionStatus.CANCELLED) {
            throw new ValidationException("Toa thuốc này không thể cập nhật trạng thái.");
        }

        PrescriptionDetailData detail = getPrescriptionDetail(prescriptionId);
        prescriptionDAO.updateStatus(
                prescriptionId,
                detail != null && detail.isEnoughStock() ? PrescriptionStatus.READY : PrescriptionStatus.WAITING_STOCK);
    }

    public void dispensePrescription(int prescriptionId) throws ValidationException {
        Prescription prescription = prescriptionDAO.findById(prescriptionId);
        if (prescription == null) {
            throw new ValidationException("Không tìm thấy toa thuốc.");
        }
        if (prescription.getStatus() == PrescriptionStatus.DISPENSED) {
            throw new ValidationException("Toa thuốc này đã được bán.");
        }
        if (prescription.getStatus() == PrescriptionStatus.CANCELLED) {
            throw new ValidationException("Toa thuốc này đã bị hủy.");
        }

        List<PrescriptionItem> items = prescriptionItemDAO.findByPrescriptionId(prescriptionId);
        if (items.isEmpty()) {
            throw new ValidationException("Toa thuốc chưa có thuốc để bán.");
        }

        List<String> stockErrors = validateStock(items);
        if (!stockErrors.isEmpty()) {
            throw new ValidationException(stockErrors);
        }

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            for (PrescriptionItem item : items) {
                allocateMedicine(conn, item);
            }

            try (PreparedStatement stmt = conn.prepareStatement(
                    "UPDATE prescriptions SET status=? WHERE id=?")) {
                stmt.setInt(1, PrescriptionStatus.DISPENSED.getValue());
                stmt.setInt(2, prescriptionId);
                stmt.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            throw new ValidationException("Không thể bán toa thuốc: " + e.getMessage());
        }
    }

    private List<PrescriptionDisplayData> buildDisplayData(List<Prescription> prescriptions) {
        List<PrescriptionDisplayData> result = new ArrayList<>();
        for (Prescription prescription : prescriptions) {
            PrescriptionDetailData detail = getPrescriptionDetail(prescription.getId());
            if (detail == null) {
                continue;
            }
            result.add(new PrescriptionDisplayData(
                    prescription.getId(),
                    prescription.getMedicalRecordId(),
                    detail.getPatientName(),
                    detail.getDoctorName(),
                    detail.getCreatedAtText(),
                    detail.getStatus(),
                    detail.getItems().size(),
                    detail.getTotalAmount(),
                    detail.isEnoughStock()));
        }
        return result;
    }

    private List<String> validateStock(List<PrescriptionItem> items) {
        List<String> errors = new ArrayList<>();
        List<MedicineDTO> medicines = medicineDAO.findAllDTO();
        for (PrescriptionItem item : items) {
            MedicineDTO medicine = medicines.stream()
                    .filter(dto -> dto.getId() == item.getMedicineId())
                    .findFirst()
                    .orElse(null);
            int available = getAvailableQuantity(item.getMedicineId());
            if (available < item.getQuantity()) {
                String medicineName = medicine != null ? medicine.getMedicineName() : "Thuốc #" + item.getMedicineId();
                errors.add(medicineName + " chỉ còn " + available + ", không đủ " + item.getQuantity() + ".");
            }
        }
        return errors;
    }

    private void allocateMedicine(Connection conn, PrescriptionItem item) throws SQLException, ValidationException {
        List<BatchAllocation> batches = new ArrayList<>();
        String selectSql = """
                SELECT id, quantity, reserved_quantity
                FROM medicine_batches
                WHERE medicine_id=? AND quantity > reserved_quantity AND expiry_date > CURDATE()
                ORDER BY expiry_date, id
                FOR UPDATE
                """;

        try (PreparedStatement stmt = conn.prepareStatement(selectSql)) {
            stmt.setInt(1, item.getMedicineId());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    batches.add(new BatchAllocation(
                            rs.getInt("id"),
                            rs.getInt("quantity"),
                            rs.getInt("reserved_quantity")));
                }
            }
        }

        int remaining = item.getQuantity();
        for (BatchAllocation batch : batches) {
            int available = batch.quantity - batch.reservedQuantity;
            if (available <= 0) {
                continue;
            }

            int used = Math.min(remaining, available);
            int newQuantity = batch.quantity - used;
            int newReservedQuantity = Math.min(batch.reservedQuantity, newQuantity);

            try (PreparedStatement stmt = conn.prepareStatement(
                    "UPDATE medicine_batches SET quantity=?, reserved_quantity=? WHERE id=?")) {
                stmt.setInt(1, newQuantity);
                stmt.setInt(2, newReservedQuantity);
                stmt.setInt(3, batch.id);
                stmt.executeUpdate();
            }

            remaining -= used;
            if (remaining == 0) {
                break;
            }
        }

        if (remaining > 0) {
            throw new ValidationException("Tồn kho đã thay đổi, vui lòng kiểm tra lại toa thuốc.");
        }
    }

    private int getAvailableQuantity(int medicineId) {
        int total = 0;
        for (MedicineBatch batch : medicineBatchDAO.findAvailableByMedicineId(medicineId)) {
            total += batch.getQuantity() - batch.getReservedQuantity();
        }
        return total;
    }

    private String formatDateTime(LocalDateTime value) {
        return value == null ? "" : value.format(DATE_TIME_FORMATTER);
    }

    private record BatchAllocation(int id, int quantity, int reservedQuantity) {
    }

    public static class PrescriptionDisplayData {
        private final int prescriptionId;
        private final int medicalRecordId;
        private final String patientName;
        private final String doctorName;
        private final String createdAtText;
        private final PrescriptionStatus status;
        private final int itemCount;
        private final BigDecimal totalAmount;
        private final boolean enoughStock;

        public PrescriptionDisplayData(int prescriptionId, int medicalRecordId, String patientName, String doctorName,
                String createdAtText, PrescriptionStatus status, int itemCount, BigDecimal totalAmount,
                boolean enoughStock) {
            this.prescriptionId = prescriptionId;
            this.medicalRecordId = medicalRecordId;
            this.patientName = patientName;
            this.doctorName = doctorName;
            this.createdAtText = createdAtText;
            this.status = status;
            this.itemCount = itemCount;
            this.totalAmount = totalAmount;
            this.enoughStock = enoughStock;
        }

        public int getPrescriptionId() {
            return prescriptionId;
        }

        public int getMedicalRecordId() {
            return medicalRecordId;
        }

        public String getPatientName() {
            return patientName;
        }

        public String getDoctorName() {
            return doctorName;
        }

        public String getCreatedAtText() {
            return createdAtText;
        }

        public PrescriptionStatus getStatus() {
            return status;
        }

        public int getItemCount() {
            return itemCount;
        }

        public BigDecimal getTotalAmount() {
            return totalAmount;
        }

        public boolean isEnoughStock() {
            return enoughStock;
        }

        public String getPrescriptionIdText() {
            return String.valueOf(prescriptionId);
        }

        public String getMedicalRecordIdText() {
            return String.valueOf(medicalRecordId);
        }
    }

    public static class PrescriptionDetailData {
        private final int prescriptionId;
        private final int medicalRecordId;
        private final String patientName;
        private final String patientPhone;
        private final String doctorName;
        private final String createdAtText;
        private final String expiresAtText;
        private final PrescriptionStatus status;
        private final boolean enoughStock;
        private final int totalPrescribedQuantity;
        private final BigDecimal totalAmount;
        private final List<PrescriptionItemDisplayData> items;

        public PrescriptionDetailData(int prescriptionId, int medicalRecordId, String patientName, String patientPhone,
                String doctorName, String createdAtText, String expiresAtText, PrescriptionStatus status,
                boolean enoughStock, int totalPrescribedQuantity, BigDecimal totalAmount,
                List<PrescriptionItemDisplayData> items) {
            this.prescriptionId = prescriptionId;
            this.medicalRecordId = medicalRecordId;
            this.patientName = patientName;
            this.patientPhone = patientPhone;
            this.doctorName = doctorName;
            this.createdAtText = createdAtText;
            this.expiresAtText = expiresAtText;
            this.status = status;
            this.enoughStock = enoughStock;
            this.totalPrescribedQuantity = totalPrescribedQuantity;
            this.totalAmount = totalAmount;
            this.items = items;
        }

        public int getPrescriptionId() {
            return prescriptionId;
        }

        public int getMedicalRecordId() {
            return medicalRecordId;
        }

        public String getPatientName() {
            return patientName;
        }

        public String getPatientPhone() {
            return patientPhone;
        }

        public String getDoctorName() {
            return doctorName;
        }

        public String getCreatedAtText() {
            return createdAtText;
        }

        public String getExpiresAtText() {
            return expiresAtText;
        }

        public PrescriptionStatus getStatus() {
            return status;
        }

        public boolean isEnoughStock() {
            return enoughStock;
        }

        public int getTotalPrescribedQuantity() {
            return totalPrescribedQuantity;
        }

        public BigDecimal getTotalAmount() {
            return totalAmount;
        }

        public List<PrescriptionItemDisplayData> getItems() {
            return items;
        }
    }

    public static class PrescriptionItemDisplayData {
        private final int itemId;
        private final int medicineId;
        private final String medicineName;
        private final String unit;
        private final int quantity;
        private final int availableQuantity;
        private final BigDecimal price;
        private final BigDecimal lineTotal;
        private final String dosage;
        private final String instruction;

        public PrescriptionItemDisplayData(int itemId, int medicineId, String medicineName, String unit, int quantity,
                int availableQuantity, BigDecimal price, BigDecimal lineTotal, String dosage, String instruction) {
            this.itemId = itemId;
            this.medicineId = medicineId;
            this.medicineName = medicineName;
            this.unit = unit;
            this.quantity = quantity;
            this.availableQuantity = availableQuantity;
            this.price = price;
            this.lineTotal = lineTotal;
            this.dosage = dosage;
            this.instruction = instruction;
        }

        public int getItemId() {
            return itemId;
        }

        public int getMedicineId() {
            return medicineId;
        }

        public String getMedicineName() {
            return medicineName;
        }

        public String getUnit() {
            return unit;
        }

        public int getQuantity() {
            return quantity;
        }

        public int getAvailableQuantity() {
            return availableQuantity;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public BigDecimal getLineTotal() {
            return lineTotal;
        }

        public String getDosage() {
            return dosage;
        }

        public String getInstruction() {
            return instruction;
        }
    }
}
