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
- Kích hoạt / vô hiệu hóa tài khoản

**File cần làm**

- GUI:

  - `GUI/Login/Login.java`

- BUS:

  - `BUS/UserBUS.java`

- DAO:

  - `DAO/UserDAO.java`

- Entity:

  - `Entity/core/User.java`
  - `Entity/core/Role.java`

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

  - `DAO/PatientDAO.java`

- Entity:

  - `Entity/core/Patient.java`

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

  - `DAO/DoctorDAO.java`

- Entity:
  - `Entity/core/Doctor.java`
  - `Entity/core/Department.java`
  - `Entity/core/Specialization.java`

---

### 4. ĐẶT LỊCH KHÁM (APPOINTMENT)

**Chức năng**

- Đặt lịch khám cho bệnh nhân
- Xác nhận / từ chối lịch khám
- Đổi trạng thái lịch khám

**File cần làm**

- BUS:

  - `BUS/AppointmentBUS.java` _(tạo mới)_

- DAO:

  - `DAO/AppointmentDAO.java` _(tạo mới)_

- Entity:

  - `Entity/medical/Appointment.java`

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

  - `BUS/MedicalRecordBUS.java` _(tạo mới)_

- DAO:

  - `DAO/MedicalRecordDAO.java` _(tạo mới)_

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

  - `BUS/DiseaseBUS.java` _(tạo mới)_

- DAO:

  - `DAO/DiseaseDAO.java` _(tạo mới)_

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

  - `BUS/PrescriptionBUS.java` _(tạo mới)_

- BUS:

  - `DAO/PrescriptionDAO.java` _(tạo mới)_
  - `DAO/MedicineDAO.java` _(tạo mới)_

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

  - `BUS/InvoiceBUS.java` _(tạo mới)_

- DAO:

  - `DAO/InvoiceDAO.java` _(tạo mới)_

- Entity:

  - `Entity/billing/Invoice.java`
  - `Entity/billing/Service.java`
  - `Entity/billing/MedicalRecordService.java`

- Enum:
  - `Entity/enums/InvoiceStatus.java`

---

## III. GỢI Ý PHÂN CHIA NHÂN SỰ

- **1 người**: User + Login + Permission
- **1 người**: Patient + Appointment
- **1 người**: MedicalRecord + Disease
- **1 người**: Pharmacy + Invoice

Mỗi người **chỉ làm BUS + DAO + test logic**, GUI làm sau hoặc phân riêng.

---

## IV. KẾT LUẬN

- Tài liệu này là **chuẩn chung của nhóm**
- Mọi code viết mới phải bám theo danh sách này
- Không tự ý trộn trách nhiệm giữa các lớp

👉 Nếu tuân thủ đúng, dự án sẽ **dễ ghép code, dễ bảo trì, không xung đột**.
