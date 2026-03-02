# DANH SÁCH CHỨC NĂNG & PHÂN CÔNG CÔNG VIỆC

Tài liệu này dùng để **thống nhất phạm vi chức năng**, **phân chia công việc trong nhóm**, và **làm rõ mỗi chức năng cần triển khai ở những file/lớp nào**, dựa trên kiến trúc **3 lớp: GUI – BUS – DAO (+ Entity, DTO)** đã được thống nhất.

---

## I. NGUYÊN TẮC CHUNG (BẮT BUỘC TUÂN THỦ)

- **GUI**: chỉ xử lý giao diện, sự kiện, validate dữ liệu cơ bản.
- **BUS**: xử lý toàn bộ nghiệp vụ, kiểm tra logic, điều phối DAO.
- **DAO**: chỉ CRUD + SQL + mapping Entity.
- **Entity**: ánh xạ bảng DB, không chứa nghiệp vụ.
- **DTO**: chỉ dùng khi cần gom / truyền dữ liệu cho GUI.

---

## II. DANH SÁCH CHỨC NĂNG THEO MODULE

### 1. QUẢN LÝ NGƯỜI DÙNG & PHÂN QUYỀN

**Chức năng**

- Đăng nhập hệ thống
- Phân quyền theo Role (Admin / Doctor / Staff)
- Quản lý Permission và gán Permission cho Role
- Kích hoạt / vô hiệu hóa tài khoản

**File cần làm**

- GUI:
  - `GUI/Login/Login.java`
  - `GUI/Admin/RoleManagement.java`

- BUS:
  - `BUS/UserBUS.java`
  - `BUS/RoleBUS.java`

- DAO:
  - `DAO/user/UserDAO.java`
  - `DAO/auth/RoleDAO.java`

- Entity:
  - `Entity/user/User.java`
  - `Entity/auth/Role.java`
  - `Entity/auth/Permission.java`
  - `Entity/auth/RolePermission.java`

- Util:
  - `util/PermissionUtil.java`

---

### 2. QUẢN LÝ BỆNH NHÂN

**Chức năng**

- Thêm bệnh nhân
- Cập nhật thông tin bệnh nhân
- Tìm kiếm / xem danh sách bệnh nhân
- Đổi trạng thái bệnh nhân (ACTIVE / INACTIVE)

**File cần làm**

- GUI:
  - `GUI/User/Patient.java`

- BUS:
  - `BUS/PatientBUS.java`

- DAO:
  - `DAO/patient/PatientDAO.java`

- Entity:
  - `Entity/patient/Patient.java`

- DTO:
  - `DTO/PatientDTO.java`

---

### 3. QUẢN LÝ BÁC SĨ – KHOA – CHUYÊN NGÀNH

**Chức năng**

- Thêm / sửa bác sĩ
- Gán bác sĩ vào khoa & chuyên ngành
- Xem danh sách bác sĩ theo khoa

**File cần làm**

- BUS:
  - `BUS/DoctorBUS.java`

- DAO:
  - `DAO/user/DoctorDAO.java`

- Entity:
  - `Entity/user/Doctor.java`
  - `Entity/organization/Department.java`
  - `Entity/organization/Specialization.java`

---

### 4. ĐẶT LỊCH KHÁM (APPOINTMENT)

**Chức năng**

- Đặt lịch khám cho bệnh nhân
- Xác nhận / từ chối lịch khám
- Đổi trạng thái lịch khám

**File cần làm**

- BUS:
  - `BUS/AppointmentBUS.java`

- DAO:
  - `DAO/patient/AppointmentDAO.java`

- Entity:
  - `Entity/patient/Appointment.java`

- Enum:
  - `Entity/enums/AppointmentStatus.java`

---

### 5. HỒ SƠ KHÁM BỆNH (MEDICAL RECORD)

**Chức năng**

- Tạo hồ sơ khám từ lịch hẹn
- Ghi triệu chứng
- Ghi chẩn đoán
- Hoàn tất / hủy hồ sơ

**File cần làm**

- BUS:
  - `BUS/MedicalRecordBUS.java`

- DAO:
  - `DAO/medical/MedicalRecordDAO.java`

- Entity:
  - `Entity/medical/MedicalRecord.java`

- DTO:
  - `DTO/MedicalRecordDTO.java`

- Enum:
  - `Entity/enums/MedicalRecordStatus.java`

---

### 6. CHẨN ĐOÁN BỆNH (DISEASE)

**Chức năng**

- Thêm bệnh vào hồ sơ khám
- Ghi chú riêng cho từng bệnh

**File cần làm**

- BUS:
  - `BUS/DiseaseBUS.java`

- DAO:
  - `DAO/medical/DiseaseDAO.java`

- Entity:
  - `Entity/medical/Disease.java`
  - `Entity/medical/MedicalRecordDisease.java`

---

### 7. KÊ TOA THUỐC (PHARMACY)

**Chức năng**

- Tạo toa thuốc cho hồ sơ khám
- Thêm thuốc vào toa
- Kiểm tra tồn kho

**File cần làm**

- BUS:
  - `BUS/PrescriptionBUS.java`

- BUS:
  - `DAO/pharmacy/PrescriptionDAO.java`
  - `DAO/pharmacy/MedicineDAO.java`

- Entity:
  - `Entity/pharmacy/Prescription.java`
  - `Entity/pharmacy/PrescriptionDetail.java`
  - `Entity/pharmacy/Medicine.java`
  - `Entity/pharmacy/Inventory.java`

- Enum:
  - `Entity/enums/MedicineStatus.java`

---

### 8. DỊCH VỤ KHÁM & HÓA ĐƠN

**Chức năng**

- Gán dịch vụ cho hồ sơ khám
- Tính tiền dịch vụ
- Tính tiền thuốc
- Lập hóa đơn
- Thanh toán

**File cần làm**

- BUS:
  - `BUS/InvoiceBUS.java`

- DAO:
  - `DAO/billing/InvoiceDAO.java`

- Entity:
  - `Entity/billing/Invoice.java`
  - `Entity/billing/Service.java`
  - `Entity/medical/MedicalRecordService.java`

- Enum:
  - `Entity/enums/InvoiceStatus.java`

---

## III. GỢI Ý PHÂN CHIA NHÂN SỰ

- **1 người**: User + Login + Role/Permission
- **1 người**: Patient + Appointment
- **1 người**: MedicalRecord + Disease
- **1 người**: Pharmacy + Invoice
- **1 người**: GUI login + User + Admin

Mỗi người **chỉ làm BUS + DAO + test logic**, GUI làm sau hoặc phân riêng.

---

## IV. KẾT LUẬN

- Tài liệu này là **chuẩn chung của nhóm**
- Mọi code viết mới phải bám theo danh sách này
- Không tự ý trộn trách nhiệm giữa các lớp

👉 Nếu tuân thủ đúng, dự án sẽ **dễ ghép code, dễ bảo trì, không xung đột**.
