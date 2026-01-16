# HƯỚNG DẪN QUY TRÌNH DAO (DATA ACCESS OBJECT)

Tài liệu này dùng để **thống nhất cách làm DAO cho toàn bộ dự án Quản Lý Hồ Sơ Bệnh Nhân**.
Mục tiêu là để **mọi thành viên viết DAO theo cùng một chuẩn**, dễ đọc, dễ bảo trì, dễ ghép module.

---

## 1. Vai trò của DAO trong mô hình 3 lớp

Trong mô hình **GUI – BUS – DAO**:

- **GUI**: giao diện, nhận thao tác người dùng
- **BUS**: xử lý nghiệp vụ, kiểm tra logic
- **DAO**: _chỉ làm việc với cơ sở dữ liệu_

👉 **DAO KHÔNG**:

- Không validate nghiệp vụ
- Không xử lý logic phức tạp
- Không làm việc trực tiếp với GUI

👉 **DAO CHỈ**:

- Thực thi SQL
- Truy xuất dữ liệu thô
- Chuyển dữ liệu từ DB → Entity

---

## 2. BaseDAO – lớp nền cho toàn bộ DAO

### 2.1 Mục đích của BaseDAO

`BaseDAO` chịu trách nhiệm:

- Quản lý **kết nối database**
- Cung cấp các hàm dùng chung:

  - `executeUpdate()` (INSERT, UPDATE, DELETE)
  - `executeQuery()` (SELECT)

Mọi DAO khác **BẮT BUỘC kế thừa BaseDAO**.

---

### 2.2 BaseDAO – Code mẫu

```java
public abstract class BaseDAO {

    protected Connection getConnection() throws SQLException {
        String url = "YourConnect";
        String user = "YourUser";
        String password = "YourPassword";
        return DriverManager.getConnection(url, user, password);
    }

    protected boolean executeUpdate(String sql, Object... params) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    protected ResultSet executeQuery(Connection conn, String sql, Object... params)
            throws SQLException {
        PreparedStatement ps = conn.prepareStatement(sql);
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
        return ps.executeQuery();
    }
}
```

---

## 3. Quy trình chuẩn khi viết một DAO

Mỗi DAO (PatientDAO, DoctorDAO, …) đều tuân theo **4 bước cố định** dưới đây.

---

### 3.1 Bước 1 – Khai báo DAO và kế thừa BaseDAO

```java
public class PatientDAO extends BaseDAO {
}
```

👉 Mục đích: sử dụng lại kết nối DB và các hàm dùng chung.

---

### 3.2 Bước 2 – Viết các hàm CRUD cơ bản

#### a) Thêm (INSERT)

```java
public boolean insert(Patient patient) {
    String sql = "INSERT INTO patient(name, gender) VALUES (?, ?)";
    return executeUpdate(sql, patient.getName(), patient.getGender());
}
```

---

#### b) Cập nhật (UPDATE)

```java
public boolean update(Patient patient) {
    String sql = "UPDATE patient SET name = ?, gender = ? WHERE id = ?";
    return executeUpdate(sql,
        patient.getName(),
        patient.getGender(),
        patient.getId()
    );
}
```

---

#### c) Xóa logic (SOFT DELETE)

```java
public boolean delete(int id) {
    String sql = "UPDATE patient SET is_deleted = 1 WHERE id = ?";
    return executeUpdate(sql, id);
}
```

👉 **KHÔNG dùng DELETE FROM**, luôn dùng xóa logic.

---

### 3.3 Bước 3 – Truy vấn SELECT và mapping dữ liệu

#### a) Tìm theo ID

```java
public Patient findById(int id) {
    String sql = "SELECT * FROM patient WHERE id = ? AND is_deleted = 0";

    try (Connection conn = getConnection();
         ResultSet rs = executeQuery(conn, sql, id)) {

        if (rs.next()) {
            return mapRow(rs);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}
```

---

#### b) Lấy danh sách

```java
public List<Patient> findAll() {
    List<Patient> list = new ArrayList<>();
    String sql = "SELECT * FROM patient WHERE is_deleted = 0";

    try (Connection conn = getConnection();
         ResultSet rs = executeQuery(conn, sql)) {

        while (rs.next()) {
            list.add(mapRow(rs));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}
```

---

### 3.4 Bước 4 – Mapping ResultSet → Entity

Mỗi DAO **BẮT BUỘC** có một hàm `mapRow()`.

```java
private Patient mapRow(ResultSet rs) throws SQLException {
    Patient p = new Patient();
    p.setId(rs.getInt("id"));
    p.setName(rs.getString("name"));
    p.setGender(rs.getString("gender"));
    return p;
}
```

👉 Giúp code rõ ràng, dễ sửa khi DB thay đổi.

---

## 4. Những nguyên tắc bắt buộc trong DAO

- ❌ DAO không gọi GUI

- ❌ DAO không xử lý nghiệp vụ

- ❌ DAO không validate dữ liệu

- ✅ DAO chỉ trả Entity hoặc List<Entity>

- ✅ Mỗi bảng DB tương ứng 1 DAO

- ✅ Mọi DAO đều kế thừa BaseDAO

---

## 5. Kết luận

- BaseDAO = **nền tảng kết nối DB**
- DAO = **SQL + mapping Entity**
- BUS = **nơi xử lý logic nghiệp vụ**

👉 Nếu toàn bộ team tuân thủ tài liệu này, code sẽ:

- Đồng nhất
- Dễ review
- Dễ mở rộng
- Dễ chấm điểm đồ án

---

**Tài liệu này dùng làm chuẩn chung cho toàn bộ nhóm.**
