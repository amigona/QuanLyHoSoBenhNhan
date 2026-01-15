# QuanLyHoSoBenhNhan

## 1. Giới thiệu

**QuanLyHoSoBenhNhan** là ứng dụng quản lý hồ sơ bệnh nhân phục vụ cho môi trường phòng khám / bệnh viện nhỏ.  
Hệ thống hỗ trợ quản lý người dùng, bác sĩ, bệnh nhân, hồ sơ khám bệnh và phân quyền truy cập theo vai trò.

Dự án được xây dựng theo **mô hình kiến trúc 3 lớp**, đảm bảo dễ bảo trì, mở rộng và đáp ứng yêu cầu đồ án học phần.

## 2. Kiến trúc hệ thống (Mô hình 3 lớp)

Dự án áp dụng **mô hình 3 lớp (3-Tier Architecture)**:

### 2.1 Presentation Layer (GUI)

- Chịu trách nhiệm giao diện và tương tác người dùng
- Không xử lý nghiệp vụ và không truy cập trực tiếp cơ sở dữ liệu

**Thư mục:**
GUI/
├── Login
├── Admin
└── User

### 2.2 Business Layer (BUS)

- Xử lý nghiệp vụ
- Kiểm tra quyền truy cập
- Gọi DAO để thao tác dữ liệu

**Thư mục:**
BUS/
├── UserBUS.java
├── DoctorBUS.java
└── PatientBUS.java

### 2.3 Data Access Layer (DAO)

- Truy cập cơ sở dữ liệu
- Thực hiện CRUD
- Không chứa logic nghiệp vụ

**Thư mục:**
DAO/
├── BaseDAO.java
├── UserDAO.java
├── DoctorDAO.java
└── PatientDAO.java

### 2.4 Entity & DTO

- **Entity**: đại diện bảng dữ liệu trong CSDL
- **DTO**: đối tượng truyền dữ liệu an toàn giữa các lớp, tránh lộ thông tin nhạy cảm

Entity/
DTO/

## 3. Công nghệ sử dụng

- **Ngôn ngữ:** Java
- **Giao diện:** Java Swing
- **Quản lý project:** Maven
- **Cơ sở dữ liệu:** MySQL / SQL Server
- **Kết nối DB:** JDBC
- **Quản lý mã nguồn:** Git & GitHub

## 4. Cách chạy project

### 4.1 Yêu cầu môi trường

- JDK 8 trở lên
- Maven
- IDE: NetBeans / IntelliJ IDEA
- Hệ quản trị CSDL (MySQL hoặc SQL Server)

---

### 4.2 Các bước chạy
