// package com.mycompany.quanlyhosobenhnhan.BUS.billing;

// import com.mycompany.quanlyhosobenhnhan.DAO.billing.BillingItemsDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.billing.BillingRecordsDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.billing.ServiceDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.medical.MedicalRecordDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.patient.PatientDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.MedicineDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.PrescriptionDAO;
// import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.PrescriptionItemDAO;
// import com.mycompany.quanlyhosobenhnhan.Entity.billing.BillingItems;
// import com.mycompany.quanlyhosobenhnhan.Entity.billing.BillingRecords;
// import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;
// import com.mycompany.quanlyhosobenhnhan.Entity.medical.MedicalRecord;
// import com.mycompany.quanlyhosobenhnhan.Entity.patient.Patient;
// import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Medicine;
// import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Prescription;
// import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.PrescriptionItem;
// import com.mycompany.quanlyhosobenhnhan.enums.BillingItemsStatus;
// import com.mycompany.quanlyhosobenhnhan.enums.BillingRecordStatus;
// import com.mycompany.quanlyhosobenhnhan.enums.MedicalRecordStatus;

// import java.math.BigDecimal;
// import java.time.LocalDateTime;
// import java.util.ArrayList;
// import java.util.List;

// public class InvoiceBUS {

//     private final BillingRecordsDAO billingRecordsDAO = new BillingRecordsDAO();
//     private final BillingItemsDAO billingItemsDAO = new BillingItemsDAO();
//     private final ServiceDAO serviceDAO = new ServiceDAO();
//     private final MedicalRecordDAO medicalRecordDAO = new MedicalRecordDAO();
//     private final PatientDAO patientDAO = new PatientDAO();
//     private final PrescriptionDAO prescriptionDAO = new PrescriptionDAO();
//     private final PrescriptionItemDAO prescriptionItemDAO = new PrescriptionItemDAO();
//     private final MedicineDAO medicineDAO = new MedicineDAO();

//     // ========================================================================
//     // DTO DÙNG CHO GIAO DIỆN (GUI)
//     // ========================================================================
//     public static class InvoiceDisplayData {
//         private final int invoiceId;
//         private final int medicalRecordId;
//         private final String patientName;
//         private final BigDecimal totalAmount;
//         private final BigDecimal paidAmount;
//         private final BillingRecordStatus status;
//         private final LocalDateTime createdAt;

//         public InvoiceDisplayData(int invoiceId, int medicalRecordId, String patientName, BigDecimal totalAmount,
//                                   BigDecimal paidAmount, BillingRecordStatus status, LocalDateTime createdAt) {
//             this.invoiceId = invoiceId;
//             this.medicalRecordId = medicalRecordId;
//             this.patientName = patientName;
//             this.totalAmount = totalAmount;
//             this.paidAmount = paidAmount;
//             this.status = status;
//             this.createdAt = createdAt;
//         }

//         public int getInvoiceId() { return invoiceId; }
//         public int getMedicalRecordId() { return medicalRecordId; }
//         public String getPatientName() { return patientName; }
//         public BigDecimal getTotalAmount() { return totalAmount; }
//         public BigDecimal getPaidAmount() { return paidAmount; }
//         public BillingRecordStatus getStatus() { return status; }
//         public LocalDateTime getCreatedAt() { return createdAt; }
//     }

//     // ========================================================================
//     // NGHIỆP VỤ LẤY DỮ LIỆU CHUẨN BỊ THANH TOÁN
//     // ========================================================================

//     /**
//      * Lấy danh sách hồ sơ khám bệnh ĐÃ HOÀN TẤT nhưng CHƯA ĐƯỢC TẠO HÓA ĐƠN
//      */
//     public List<MedicalRecord> getPendingMedicalRecords() {
//         List<MedicalRecord> allRecords = medicalRecordDAO.findAll();
//         List<MedicalRecord> pendingRecords = new ArrayList<>();

//         for (MedicalRecord record : allRecords) {
//             if (record.getStatus() == MedicalRecordStatus.COMPLETED) {
//                 BillingRecords invoice = billingRecordsDAO.findByMedicalRecordId(record.getId());
//                 if (invoice == null || invoice.getStatus() == BillingRecordStatus.UNPAID) {
//                     pendingRecords.add(record);
//                 }
//             }
//         }
//         return pendingRecords;
//     }

//     public Patient getPatientByMedicalRecordId(int recordId) {
//         MedicalRecord record = medicalRecordDAO.findById(recordId);
//         if (record != null) {
//             return patientDAO.findById(record.getPatientId());
//         }
//         return null;
//     }

//     public List<Service> getAllActiveServices() {
//         List<Service> all = serviceDAO.findAll();
//         List<Service> active = new ArrayList<>();
//         for (Service s : all) {
//             if (s.getStatus() == 1) { // 1 = ACTIVE
//                 active.add(s);
//             }
//         }
//         return active;
//     }

//     /**
//      * Tính tổng tiền thuốc của một hồ sơ khám
//      */
//     public BigDecimal calculateMedicineTotal(int medicalRecordId) {
//         BigDecimal total = BigDecimal.ZERO;
//         Prescription prescription = prescriptionDAO.findByMedicalRecordId(medicalRecordId);
//         if (prescription != null) {
//             List<PrescriptionItem> items = prescriptionItemDAO.findByPrescriptionId(prescription.getId());
//             for (PrescriptionItem item : items) {
//                 BigDecimal itemTotal = item.getPrice().multiply(new BigDecimal(item.getQuantity()));
//                 total = total.add(itemTotal);
//             }
//         }
//         return total;
//     }

//     public List<PrescriptionItem> getPrescriptionItemsByRecord(int medicalRecordId) {
//         Prescription prescription = prescriptionDAO.findByMedicalRecordId(medicalRecordId);
//         if (prescription != null) {
//             return prescriptionItemDAO.findByPrescriptionId(prescription.getId());
//         }
//         return new ArrayList<>();
//     }

//     public String getMedicineName(int medicineId) {
//         Medicine med = medicineDAO.findById(medicineId);
//         return med != null ? med.getMedicineName() : "Thuốc ID: " + medicineId;
//     }

//     // ========================================================================
//     // NGHIỆP VỤ TẠO VÀ THANH TOÁN HÓA ĐƠN
//     // ========================================================================

//     /**
//      * Tạo hóa đơn mới cho một hồ sơ kèm theo danh sách dịch vụ bác sĩ đã chỉ định
//      */
//     public String generateInvoice(int medicalRecordId, List<Service> appliedServices) {
//         if (billingRecordsDAO.findByMedicalRecordId(medicalRecordId) != null) {
//             return "Hồ sơ này đã có hóa đơn, không thể tạo thêm!";
//         }

//         // 1. Tính tiền
//         BigDecimal medicineTotal = calculateMedicineTotal(medicalRecordId);
//         BigDecimal serviceTotal = BigDecimal.ZERO;
//         for (Service s : appliedServices) {
//             serviceTotal = serviceTotal.add(s.getPrice());
//         }
//         BigDecimal grandTotal = medicineTotal.add(serviceTotal);

//         // 2. Lưu BillingRecord (Hóa đơn tổng)
//         BillingRecords newInvoice = new BillingRecords();
//         newInvoice.setMedicalRecordId(medicalRecordId);
//         newInvoice.setTotalAmount(grandTotal);
//         newInvoice.setPaidAmount(BigDecimal.ZERO);
//         newInvoice.setStatus(BillingRecordStatus.UNPAID);

//         Long invoiceIdLong = billingRecordsDAO.insertAndReturnId(newInvoice);
//         if (invoiceIdLong == null) return "Lỗi khi tạo hóa đơn trong CSDL.";
//         int invoiceId = invoiceIdLong.intValue();

//         // 3. Lưu chi tiết các dịch vụ vào BillingItems
//         for (Service s : appliedServices) {
//             BillingItems item = new BillingItems();
//             item.setBillingRecordId(invoiceId);
//             item.setServiceId(s.getId());
//             item.setItemType(s.getId()); // Tham chiếu tới dịch vụ
//             item.setItemName(s.getServiceName());
//             item.setPrice(s.getPrice());
//             item.setStatus(BillingItemsStatus.PENDING.getValue());
//             billingItemsDAO.insert(item);
//         }

//         return null; // Trả về null nghĩa là thành công
//     }

//     public List<InvoiceDisplayData> getAllInvoicesForDisplay() {
//         List<BillingRecords> invoices = billingRecordsDAO.findAll();
//         List<InvoiceDisplayData> displayList = new ArrayList<>();

//         for (BillingRecords invoice : invoices) {
//             Patient p = getPatientByMedicalRecordId(invoice.getMedicalRecordId());
//             String pName = (p != null) ? p.getFullName() : "Không rõ";
//             displayList.add(new InvoiceDisplayData(
//                     invoice.getId(), invoice.getMedicalRecordId(), pName,
//                     invoice.getTotalAmount(), invoice.getPaidAmount(),
//                     invoice.getStatus(), invoice.getCreatedAt()
//             ));
//         }
//         return displayList;
//     }

//     public List<BillingItems> getInvoiceItems(int invoiceId) {
//         return billingItemsDAO.findByBillingRecordId(invoiceId);
//     }

//     /**
//      * Nhận tiền và cập nhật trạng thái thanh toán
//      */
//     public String processPayment(int invoiceId, BigDecimal cashReceived) {
//         BillingRecords invoice = billingRecordsDAO.findById(invoiceId);
//         if (invoice == null) return "Hóa đơn không tồn tại.";
//         if (invoice.getStatus() == BillingRecordStatus.PAID) return "Hóa đơn này đã được thanh toán rồi.";

//         if (cashReceived.compareTo(invoice.getTotalAmount()) < 0) {
//             return "Số tiền khách đưa không đủ để thanh toán!";
//         }

//         // Cập nhật hóa đơn
//         boolean updatePayment = billingRecordsDAO.updatePayment(invoiceId, invoice.getTotalAmount()); 
//         boolean updateStatus = billingRecordsDAO.updateStatus(invoiceId, BillingRecordStatus.PAID);

//         // Cập nhật trạng thái các mục dịch vụ thành COMPLETED
//         List<BillingItems> items = billingItemsDAO.findByBillingRecordId(invoiceId);
//         for (BillingItems item : items) {
//             billingItemsDAO.updateStatus(item.getId(), BillingItemsStatus.COMPLETED);
//         }

//         return (updatePayment && updateStatus) ? null : "Lỗi Database khi cập nhật thanh toán.";
//     }
// }
