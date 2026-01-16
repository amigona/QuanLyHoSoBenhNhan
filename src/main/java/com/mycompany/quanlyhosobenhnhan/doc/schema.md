# QuanLyHoSoBenhNhan - Database Schema

## Tổng quan

Dự án **QuanLyHoSoBenhNhan** sử dụng các Entity để đại diện cho các bảng trong cơ sở dữ liệu. Các Entity được tổ chức theo các gói (packages) để dễ quản lý. Entity cơ bản [`BaseEntity`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/base/BaseEntity.java) cung cấp các thuộc tính chung cho hầu hết các Entity khác. Các enum được sử dụng để định nghĩa các trạng thái hoặc loại dữ liệu cố định.

Dưới đây là danh sách chi tiết các Entity, vai trò của chúng trong hệ thống, và mô tả các thuộc tính.

## 1. BaseEntity (Gói base)

**Vai trò:** Lớp trừu tượng cơ bản cung cấp các thuộc tính chung cho tất cả Entity, hỗ trợ quản lý vòng đời dữ liệu như tạo, cập nhật, và xóa mềm (soft delete).

**Thuộc tính:**

- `id` (int): Khóa chính duy nhất của Entity.
- `createdAt` (LocalDateTime): Thời gian tạo bản ghi.
- `updatedAt` (LocalDateTime): Thời gian cập nhật gần nhất (được cập nhật qua phương thức `markUpdated()`).
- `isDeleted` (boolean): Cờ đánh dấu xóa mềm (soft delete).
- `deletedAt` (LocalDateTime): Thời gian xóa mềm (được đặt khi gọi `softDelete()`).

## 2. Các Enum (Gói enums)

### MedicineStatus

**Vai trò:** Định nghĩa trạng thái của thuốc trong hệ thống quản lý dược phẩm.

**Giá trị:**

- `AVAILABLE`: Thuốc có sẵn.
- `OUT_OF_STOCK`: Thuốc hết hàng.
- `EXPIRED`: Thuốc đã hết hạn.

### PatientStatus

**Vai trò:** Định nghĩa trạng thái của bệnh nhân.

**Giá trị:**

- `ACTIVE`: Bệnh nhân đang hoạt động.
- `INACTIVE`: Bệnh nhân không hoạt động.

### MedicalRecordStatus

**Vai trò:** Định nghĩa trạng thái của hồ sơ bệnh án.

**Giá trị:**

- `CREATED`: Hồ sơ vừa được tạo.
- `IN_PROGRESS`: Hồ sơ đang được xử lý.
- `COMPLETED`: Hồ sơ đã hoàn thành.
- `CANCELLED`: Hồ sơ bị hủy.

### InvoiceStatus

**Vai trò:** Định nghĩa trạng thái thanh toán của hóa đơn.

**Giá trị:**

- `UNPAID`: Chưa thanh toán.
- `PAID`: Đã thanh toán.
- `CANCELLED`: Hóa đơn bị hủy.

### AppointmentStatus

**Vai trò:** Định nghĩa trạng thái của lịch hẹn.

**Giá trị:**

- `PENDING`: Đang chờ xác nhận.
- `ACCEPTED`: Đã chấp nhận.
- `REJECTED`: Bị từ chối.
- `RESCHEDULED`: Đã dời lịch.

## 3. Entity Core (Gói core)

### User

**Vai trò:** Đại diện cho tài khoản người dùng trong hệ thống, dùng để xác thực và phân quyền.

**Thuộc tính:**

- `username` (String): Tên đăng nhập.
- `passwordHash` (String): Mật khẩu đã mã hóa.
- `roleId` (int): ID của vai trò (liên kết với [`Role`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/core/Role.java)).
- `active` (boolean): Trạng thái hoạt động của tài khoản.

### Staff

**Vai trò:** Đại diện cho nhân viên trong hệ thống (không phải bác sĩ), liên kết với tài khoản người dùng.

**Thuộc tính:**

- `userId` (int): ID của tài khoản người dùng (liên kết với [`User`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/core/User.java)).
- `staffName` (String): Tên nhân viên.
- `phone` (String): Số điện thoại.
- `email` (String): Địa chỉ email.

### Specialization

**Vai trò:** Đại diện cho chuyên khoa của bác sĩ.

**Thuộc tính:**

- `specializationName` (String): Tên chuyên khoa.
- `departmentId` (int): ID của khoa (liên kết với [`Department`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/core/Department.java)).
- `description` (String): Mô tả chuyên khoa.

### Patient

**Vai trò:** Đại diện cho thông tin bệnh nhân.

**Thuộc tính:**

- `patientName` (String): Tên bệnh nhân.
- `dateOfBirth` (LocalDate): Ngày sinh.
- `gender` (String): Giới tính.
- `phone` (String): Số điện thoại.
- `address` (String): Địa chỉ.
- `status` ([`PatientStatus`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/enums/PatientStatus.java)): Trạng thái bệnh nhân.

### Doctor

**Vai trò:** Đại diện cho thông tin bác sĩ.

**Thuộc tính:**

- `doctorName` (String): Tên bác sĩ.
- `specializationId` (int): ID của chuyên khoa (liên kết với [`Specialization`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/core/Specialization.java)).
- `phone` (String): Số điện thoại.
- `email` (String): Địa chỉ email.
- `userId` (int): ID của tài khoản người dùng (liên kết với [`User`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/core/User.java)).

### Role

**Vai trò:** Đại diện cho vai trò người dùng trong hệ thống (ví dụ: Admin, Doctor, Staff).

**Thuộc tính:**

- `roleName` (String): Tên vai trò.
- `description` (String): Mô tả vai trò.

### Department

**Vai trò:** Đại diện cho khoa trong bệnh viện.

**Thuộc tính:**

- `departmentName` (String): Tên khoa.
- `description` (String): Mô tả khoa.

## 4. Entity Medical (Gói medical)

### MedicalRecord

**Vai trò:** Đại diện cho hồ sơ bệnh án của bệnh nhân trong một lần khám.

**Thuộc tính:**

- `appointmentId` (int): ID của lịch hẹn (liên kết với [`Appointment`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/medical/Appointment.java)).
- `patientId` (int): ID của bệnh nhân (liên kết với [`Patient`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/core/Patient.java)).
- `doctorId` (int): ID của bác sĩ chính (liên kết với [`Doctor`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/core/Doctor.java)).
- `visitDate` (LocalDateTime): Thời gian thăm khám.
- `symptomsNote` (String): Ghi chú triệu chứng.
- `diagnosisNote` (String): Ghi chú chẩn đoán.
- `status` ([`MedicalRecordStatus`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/enums/MedicalRecordStatus.java)): Trạng thái hồ sơ.

### Appointment

**Vai trò:** Đại diện cho lịch hẹn khám bệnh.

**Thuộc tính:**

- `patientId` (int): ID của bệnh nhân (liên kết với [`Patient`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/core/Patient.java)).
- `doctorId` (int): ID của bác sĩ (liên kết với [`Doctor`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/core/Doctor.java)).
- `requestedTime` (LocalDateTime): Thời gian yêu cầu hẹn.
- `confirmedTime` (LocalDateTime): Thời gian xác nhận hẹn.
- `status` ([`AppointmentStatus`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/enums/AppointmentStatus.java)): Trạng thái lịch hẹn.
- `note` (String): Ghi chú thêm.

### Disease

**Vai trò:** Đại diện cho danh sách bệnh tật.

**Thuộc tính:**

- `diseaseName` (String): Tên bệnh.
- `description` (String): Mô tả bệnh.

### MedicalRecordDisease

**Vai trò:** Liên kết giữa hồ sơ bệnh án và bệnh tật (bảng trung gian).

**Thuộc tính:**

- `recordId` (int): ID của hồ sơ bệnh án (liên kết với [`MedicalRecord`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/medical/MedicalRecord.java)).
- `diseaseId` (int): ID của bệnh (liên kết với [`Disease`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/medical/Disease.java)).
- `note` (String): Ghi chú liên quan đến bệnh trong hồ sơ.

## 5. Entity Pharmacy (Gói pharmacy)

### Supplier

**Vai trò:** Đại diện cho nhà cung cấp thuốc.

**Thuộc tính:**

- `supplierName` (String): Tên nhà cung cấp.
- `phone` (String): Số điện thoại.
- `address` (String): Địa chỉ.

### PrescriptionDetail

**Vai trò:** Chi tiết đơn thuốc trong một đơn kê (không kế thừa BaseEntity, dùng cho liên kết).

**Thuộc tính:**

- `prescriptionId` (int): ID của đơn kê (liên kết với [`Prescription`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/pharmacy/Prescription.java)).
- `medicineId` (int): ID của thuốc (liên kết với [`Medicine`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/pharmacy/Medicine.java)).
- `quantity` (int): Số lượng thuốc.
- `dosage` (String): Liều lượng.
- `usageInstruction` (String): Hướng dẫn sử dụng.
- `price` (BigDecimal): Giá thuốc tại thời điểm kê.

### Medicine

**Vai trò:** Đại diện cho thông tin thuốc.

**Thuộc tính:**

- `medicineName` (String): Tên thuốc.
- `unit` (String): Đơn vị (ví dụ: viên, ml).
- `price` (BigDecimal): Giá niêm yết.
- `expirationDate` (LocalDate): Ngày hết hạn.
- `supplierId` (int): ID của nhà cung cấp (liên kết với [`Supplier`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/pharmacy/Supplier.java)).
- `status` ([`MedicineStatus`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/enums/MedicineStatus.java)): Trạng thái thuốc.

### Prescription

**Vai trò:** Đại diện cho đơn kê thuốc liên kết với hồ sơ bệnh án.

**Thuộc tính:**

- `recordId` (int): ID của hồ sơ bệnh án (liên kết với [`MedicalRecord`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/medical/MedicalRecord.java)).
- `note` (String): Ghi chú đơn thuốc.

### Inventory

**Vai trò:** Quản lý tồn kho thuốc.

**Thuộc tính:**

- `medicineId` (int): ID của thuốc (liên kết với [`Medicine`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/pharmacy/Medicine.java)).
- `quantityInStock` (int): Số lượng tồn kho.
- `lastUpdated` (LocalDateTime): Thời gian cập nhật gần nhất.

## 6. Entity Billing (Gói billing)

### Service

**Vai trò:** Đại diện cho dịch vụ y tế (ví dụ: khám bệnh, xét nghiệm).

**Thuộc tính:**

- `serviceName` (String): Tên dịch vụ.
- `price` (BigDecimal): Giá niêm yết.
- `description` (String): Mô tả dịch vụ.
- `isActive` (boolean): Trạng thái hoạt động của dịch vụ.

### Invoice

**Vai trò:** Đại diện cho hóa đơn thanh toán cho một hồ sơ bệnh án.

**Thuộc tính:**

- `recordId` (int): ID của hồ sơ bệnh án (liên kết với [`MedicalRecord`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/medical/MedicalRecord.java)).
- `serviceTotal` (BigDecimal): Tổng tiền dịch vụ.
- `medicineTotal` (BigDecimal): Tổng tiền thuốc.
- `totalAmount` (BigDecimal): Tổng tiền hóa đơn.
- `paymentStatus` ([`InvoiceStatus`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/enums/InvoiceStatus.java)): Trạng thái thanh toán.

### MedicalRecordService

**Vai trò:** Liên kết giữa hồ sơ bệnh án và dịch vụ sử dụng (bảng trung gian).

**Thuộc tính:**

- `recordId` (int): ID của hồ sơ bệnh án (liên kết với [`MedicalRecord`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/medical/MedicalRecord.java)).
- `serviceId` (int): ID của dịch vụ (liên kết với [`Service`](src/main/java/com/mycompany/quanlyhosobenhnhan/Entity/billing/Service.java)).
- `quantity` (int): Số lượng dịch vụ.
- `price` (BigDecimal): Giá dịch vụ tại thời điểm khám.
