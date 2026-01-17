# Tự động tạo bảng MySQL bằng Java thuần (JDBC)

## 1. Mục tiêu

Tài liệu này mô tả **cách tự động tạo bảng trong MySQL khi ứng dụng Java khởi động**, áp dụng cho:

- Java thuần
- JDBC
- Không dùng JPA / Hibernate
- Kiến trúc 3 lớp (UI – BUS – DAO)

Mục tiêu là giúp **toàn bộ thành viên trong nhóm hiểu đúng, làm đúng và làm giống nhau**.

---

## 2. Nguyên tắc cốt lõi

### 2.1. Java thuần KHÔNG tự sinh bảng

- Java **không có khả năng tự tạo bảng** nếu không dùng ORM
- Việc tạo bảng phải **chủ động bằng SQL**

➡️ Cách đúng:

- Dùng câu lệnh SQL `CREATE TABLE IF NOT EXISTS`
- Gửi SQL xuống MySQL khi app khởi động

---

## 3. Kiến trúc chuẩn

### 3.1. Vị trí code tạo bảng

❌ Không đặt trong DAO
❌ Không đặt trong BUS
✔️ Tạo **class riêng chuyên khởi tạo database**

```
com.mycompany.infrastructure
 └── DatabaseInitializer.java
```

---

## 4. DatabaseInitializer – Trách nhiệm

### 4.1. DatabaseInitializer chỉ làm 1 việc

- Tạo bảng nếu **chưa tồn tại**
- Không CRUD
- Không chứa nghiệp vụ

### 4.2. Chạy đúng 1 lần khi app start

- Gọi trong `main()` hoặc entry point

---

## 5. Ví dụ DatabaseInitializer (chuẩn)

```java
public class DatabaseInitializer {

    public static void init() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS patients (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    full_name VARCHAR(100) NOT NULL,
                    birth_date DATE,
                    gender ENUM('MALE','FEMALE','OTHER'),
                    phone VARCHAR(20),
                    address VARCHAR(255),
                    status VARCHAR(20),

                    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                    updated_at DATETIME,
                    is_deleted BOOLEAN DEFAULT FALSE,
                    deleted_at DATETIME
                )
            """);

        } catch (SQLException e) {
            throw new RuntimeException("Khởi tạo database thất bại", e);
        }
    }
}
```

---

## 6. Gọi DatabaseInitializer ở đâu?

### 6.1. Trong entry point

```java
public class Main {
    public static void main(String[] args) {
        DatabaseInitializer.init();
        new MainFrame().setVisible(true);
    }
}
```

➡️ Đảm bảo bảng **luôn tồn tại trước khi DAO chạy**

---

## 7. Quy ước bắt buộc cho toàn nhóm

### 7.1. Naming Convention

| Thành phần | Quy ước                           |
| ---------- | --------------------------------- |
| Tên bảng   | số nhiều, snake_case (`patients`) |
| Tên cột    | snake_case (`full_name`)          |
| Java field | camelCase (`fullName`)            |

❌ Không dùng `name`, `dob` mơ hồ
✔️ Dùng `full_name`, `birth_date`

---

## 8. Phân vai rõ ràng giữa các layer

| Layer               | Trách nhiệm         |
| ------------------- | ------------------- |
| DatabaseInitializer | Tạo bảng            |
| DAO                 | CRUD                |
| BUS                 | Nghiệp vụ, validate |
| UI                  | Hiển thị, tương tác |

➡️ DAO **không được tạo bảng**

---

## 9. Xử lý thời gian (Best Practice)

### 9.1. Khi CREATE

- `created_at`: có
- `updated_at`: NULL

```sql
created_at DATETIME DEFAULT CURRENT_TIMESTAMP
```

### 9.2. Khi UPDATE

- Set `updated_at = CURRENT_TIMESTAMP`

```sql
UPDATE patients
SET full_name = ?, updated_at = CURRENT_TIMESTAMP
WHERE id = ?
```

---

## 10. Lỗi thường gặp & cách tránh

### ❌ Lệch tên bảng

- Tạo `patients`
- DAO dùng `patient`

➡️ Phải thống nhất tuyệt đối

---

### ❌ Lệch tên cột

- DB: `full_name`
- DAO: `name`

➡️ MySQL sẽ báo lỗi ngay

---

## 11. Kết luận

> **Java thuần hoàn toàn có thể tự động tạo bảng**, nhưng phải làm **chủ động bằng SQL**, đúng kiến trúc và đúng vai trò từng layer.

Cách này:

- Dễ kiểm soát
- Phù hợp học OOP
- Chuẩn cho dự án nhóm
- Không phụ thuộc framework

---
