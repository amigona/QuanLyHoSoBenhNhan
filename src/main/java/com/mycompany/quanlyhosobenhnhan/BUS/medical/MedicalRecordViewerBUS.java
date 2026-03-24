package com.mycompany.quanlyhosobenhnhan.BUS.medical;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.UserDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.billing.InvoiceDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.billing.InvoiceItemDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.billing.ServiceDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.medical.MedicalRecordDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.medical.MedicalRecordDiagnosisDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.medical.MedicalRecordSymptomDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.organization.DoctorDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.patient.PatientDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Invoice;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.InvoiceItem;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecordDiagnosis;
import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecordSymptom;
import com.mycompany.quanlyhosobenhnhan.Entity.organization.Doctor;
import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
import com.mycompany.quanlyhosobenhnhan.enums.InvoiceStatus;

public class MedicalRecordViewerBUS {
    private final MedicalRecordDAO medicalRecordDAO = new MedicalRecordDAO();
    private final MedicalRecordSymptomDAO symptomDAO = new MedicalRecordSymptomDAO();
    private final MedicalRecordDiagnosisDAO diagnosisDAO = new MedicalRecordDiagnosisDAO();
    private final InvoiceDAO invoiceDAO = new InvoiceDAO();
    private final InvoiceItemDAO invoiceItemDAO = new InvoiceItemDAO();
    private final PatientDAO patientDAO = new PatientDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();
    private final UserDAO userDAO = new UserDAO();
    private final ServiceDAO serviceDAO = new ServiceDAO();

    public List<MedicalRecordDisplayData> getAllMedicalRecords() {
        List<MedicalRecordDisplayData> result = new ArrayList<>();
        for (MedicalRecord record : medicalRecordDAO.findAll()) {
            result.add(buildDisplayData(record));
        }
        return result;
    }

    public List<MedicalRecordDisplayData> getMedicalRecordsByDoctor(int doctorId) {
        List<MedicalRecordDisplayData> result = new ArrayList<>();
        for (MedicalRecord record : medicalRecordDAO.findByDoctorId(doctorId)) {
            result.add(buildDisplayData(record));
        }
        return result;
    }

    public MedicalRecordInvoiceData getInvoiceData(int medicalRecordId) {
        if (medicalRecordId <= 0) {
            return null;
        }

        MedicalRecord record = medicalRecordDAO.findById(medicalRecordId);
        Invoice invoice = invoiceDAO.findByMedicalRecordId(medicalRecordId);
        if (record == null || invoice == null) {
            return null;
        }

        Patient patient = patientDAO.findById(record.getPatientId());
        Doctor doctor = doctorDAO.findById(record.getDoctorId());
        User doctorUser = doctor != null ? userDAO.findById(doctor.getUserId()) : null;

        List<InvoiceItemData> items = new ArrayList<>();
        for (InvoiceItem invoiceItem : invoiceItemDAO.findByInvoiceId(invoice.getId())) {
            String itemName = invoiceItem.getItemName();
            if ((itemName == null || itemName.isBlank()) && invoiceItem.getServiceId() > 0) {
                Service service = serviceDAO.findById(invoiceItem.getServiceId());
                itemName = service != null ? service.getServiceName() : "Dịch vụ #" + invoiceItem.getServiceId();
            }
            if (itemName == null || itemName.isBlank()) {
                itemName = "Chi tiết #" + invoiceItem.getId();
            }
            items.add(new InvoiceItemData(
                    itemName,
                    invoiceItem.getPrice(),
                    invoiceItem.getStatus()));
        }

        return new MedicalRecordInvoiceData(
                invoice.getId(),
                record.getId(),
                patient != null ? patient.getFullName() : "Không rõ bệnh nhân",
                doctorUser != null ? doctorUser.getFullName() : "Không rõ bác sĩ",
                invoice.getCreatedAt(),
                invoice.getTotalAmount(),
                invoice.getPaidAmount(),
                invoice.getStatus(),
                items);
    }

    public List<MedicalRecordInvoiceData> getAllInvoices() {
        List<MedicalRecordInvoiceData> result = new ArrayList<>();
        for (Invoice invoice : invoiceDAO.findAll()) {
            MedicalRecordInvoiceData data = getInvoiceDataByInvoiceId(invoice.getId());
            if (data != null) {
                result.add(data);
            }
        }
        return result;
    }

    public List<MedicalRecordInvoiceData> getInvoicesByDoctor(int doctorId) {
        List<MedicalRecordInvoiceData> result = new ArrayList<>();
        if (doctorId <= 0) {
            return result;
        }

        for (MedicalRecord record : medicalRecordDAO.findByDoctorId(doctorId)) {
            MedicalRecordInvoiceData data = getInvoiceData(record.getId());
            if (data != null) {
                result.add(data);
            }
        }
        return result;
    }

    public MedicalRecordInvoiceData getInvoiceDataByInvoiceId(int invoiceId) {
        if (invoiceId <= 0) {
            return null;
        }

        Invoice invoice = invoiceDAO.findById(invoiceId);
        if (invoice == null) {
            return null;
        }
        return getInvoiceData(invoice.getMedicalRecordId());
    }

    private MedicalRecordDisplayData buildDisplayData(MedicalRecord record) {
        Patient patient = patientDAO.findById(record.getPatientId());
        Doctor doctor = doctorDAO.findById(record.getDoctorId());
        User doctorUser = doctor != null ? userDAO.findById(doctor.getUserId()) : null;
        List<String> symptoms = symptomDAO.findByMedicalRecordId(record.getId())
                .stream()
                .map(MedicalRecordSymptom::getSymptom)
                .toList();
        List<String> diagnoses = diagnosisDAO.findByMedicalRecordId(record.getId())
                .stream()
                .map(MedicalRecordDiagnosis::getDiagnosis)
                .toList();
        Invoice invoice = invoiceDAO.findByMedicalRecordId(record.getId());

        return new MedicalRecordDisplayData(
                record.getId(),
                patient != null ? patient.getFullName() : "Không rõ bệnh nhân",
                patient != null ? safeText(patient.getPhone()) : "-",
                doctorUser != null ? doctorUser.getFullName() : "Không rõ bác sĩ",
                record.getCreatedAt(),
                String.join(", ", symptoms),
                String.join(", ", diagnoses),
                invoice != null,
                invoice != null ? invoice.getStatus() : null);
    }

    private String safeText(String value) {
        return value == null || value.isBlank() ? "-" : value;
    }

    public static class MedicalRecordDisplayData {
        private final int medicalRecordId;
        private final String patientName;
        private final String patientPhone;
        private final String doctorName;
        private final LocalDateTime createdAt;
        private final String symptoms;
        private final String diagnoses;
        private final boolean hasInvoice;
        private final InvoiceStatus invoiceStatus;

        public MedicalRecordDisplayData(int medicalRecordId, String patientName, String patientPhone, String doctorName,
                LocalDateTime createdAt, String symptoms, String diagnoses, boolean hasInvoice,
                InvoiceStatus invoiceStatus) {
            this.medicalRecordId = medicalRecordId;
            this.patientName = patientName;
            this.patientPhone = patientPhone;
            this.doctorName = doctorName;
            this.createdAt = createdAt;
            this.symptoms = symptoms;
            this.diagnoses = diagnoses;
            this.hasInvoice = hasInvoice;
            this.invoiceStatus = invoiceStatus;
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

        public LocalDateTime getCreatedAt() {
            return createdAt;
        }

        public String getSymptoms() {
            return symptoms;
        }

        public String getDiagnoses() {
            return diagnoses;
        }

        public boolean hasInvoice() {
            return hasInvoice;
        }

        public InvoiceStatus getInvoiceStatus() {
            return invoiceStatus;
        }
    }

    public static class MedicalRecordInvoiceData {
        private final int invoiceId;
        private final int medicalRecordId;
        private final String patientName;
        private final String doctorName;
        private final LocalDateTime createdAt;
        private final BigDecimal totalAmount;
        private final BigDecimal paidAmount;
        private final InvoiceStatus status;
        private final List<InvoiceItemData> items;

        public MedicalRecordInvoiceData(int invoiceId, int medicalRecordId, String patientName, String doctorName,
                LocalDateTime createdAt, BigDecimal totalAmount, BigDecimal paidAmount, InvoiceStatus status,
                List<InvoiceItemData> items) {
            this.invoiceId = invoiceId;
            this.medicalRecordId = medicalRecordId;
            this.patientName = patientName;
            this.doctorName = doctorName;
            this.createdAt = createdAt;
            this.totalAmount = totalAmount;
            this.paidAmount = paidAmount;
            this.status = status;
            this.items = items;
        }

        public int getInvoiceId() {
            return invoiceId;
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

        public LocalDateTime getCreatedAt() {
            return createdAt;
        }

        public BigDecimal getTotalAmount() {
            return totalAmount;
        }

        public BigDecimal getPaidAmount() {
            return paidAmount;
        }

        public InvoiceStatus getStatus() {
            return status;
        }

        public List<InvoiceItemData> getItems() {
            return items;
        }
    }

    public static class InvoiceItemData {
        private final String itemName;
        private final BigDecimal price;
        private final int status;

        public InvoiceItemData(String itemName, BigDecimal price, int status) {
            this.itemName = itemName;
            this.price = price;
            this.status = status;
        }

        public String getItemName() {
            return itemName;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public int getStatus() {
            return status;
        }
    }
}
