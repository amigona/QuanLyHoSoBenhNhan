# HƯỚNG DẪN QUY TRÌNH DAO (DATA ACCESS OBJECT)

Tài liệu này dùng để **thống nhất cách xây dựng DAO cho toàn bộ dự án Quản Lý Hồ Sơ Bệnh Nhân**.

Mục tiêu:

- Đồng bộ cách viết DAO trong toàn dự án
- Tránh rò rỉ tài nguyên JDBC
- Dễ mở rộng, dễ bảo trì
- Phù hợp mô hình **GUI – BUS – DAO**
- Không sử dụng JPA / ORM

---

## 1. Vai trò của DAO trong mô hình 3 lớp

Trong mô hình **GUI – BUS – DAO**:

- **GUI**
  Hiển thị giao diện, nhận thao tác người dùng
  → _KHÔNG làm việc với JDBC_

- **BUS (Business Layer)**
  Xử lý nghiệp vụ, kiểm tra logic
  → _KHÔNG viết SQL_

- **DAO (Data Access Object)**
  Truy cập cơ sở dữ liệu
  → _CHỈ làm việc với SQL và JDBC_

### DAO KHÔNG ĐƯỢC

- ❌ Xử lý logic nghiệp vụ
- ❌ Validate dữ liệu đầu vào
- ❌ Gọi GUI
- ❌ Quản lý giao diện hoặc luồng người dùng

### DAO CHỈ ĐƯỢC

- ✅ Thực thi SQL
- ✅ Lấy dữ liệu từ database
- ✅ Mapping dữ liệu DB → Entity
- ✅ Trả về Entity hoặc List<Entity>

---

## 2. BaseDAO – lớp nền cho toàn bộ DAO

### 2.1 Mục đích của BaseDAO

`BaseDAO` là lớp **bắt buộc** mà tất cả DAO phải kế thừa.

Chịu trách nhiệm:

- Quản lý **kết nối database**
- Quản lý **PreparedStatement, ResultSet**
- Tránh **rò rỉ tài nguyên JDBC**
- Cung cấp hàm dùng chung cho toàn hệ thống

---

### 2.2 Nguyên tắc thiết kế BaseDAO

- Sử dụng **Generic `<T>`**
- DAO con **không trực tiếp làm việc với ResultSet**
- BaseDAO **đóng toàn bộ tài nguyên JDBC**
- DAO con **chỉ viết SQL + mapping**

---

### 2.3 BaseDAO – Code chuẩn

```java
public abstract class BaseDAO<T> {

    protected abstract T mapResultSet(ResultSet rs) throws SQLException;

    protected boolean executeUpdate(String sql, Object... params) {
        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            setParameters(stmt, params);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            logError(e);
            return false;
        }
    }

    protected List<T> executeQuery(String sql, Object... params) {
        List<T> list = new ArrayList<>();

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            setParameters(stmt, params);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSet(rs));
                }
            }
        } catch (SQLException e) {
            logError(e);
        }

        return list;
    }

    protected T executeQuerySingle(String sql, Object... params) {
        List<T> list = executeQuery(sql, params);
        return list.isEmpty() ? null : list.get(0);
    }

    private void setParameters(PreparedStatement stmt, Object... params)
            throws SQLException {
        if (params == null) return;
        for (int i = 0; i < params.length; i++) {
            stmt.setObject(i + 1, params[i]);
        }
    }

    protected void logError(Exception e) {
        Logger.getLogger(getClass().getName())
              .log(Level.SEVERE, "Database error", e);
    }
}
```

---

## 3. Quy trình chuẩn khi viết một DAO

Mỗi DAO (PatientDAO, DoctorDAO, …) **bắt buộc tuân theo quy trình 4 bước** dưới đây.

---

### 3.1 Bước 1 – Khai báo DAO và kế thừa BaseDAO

```java
public class PatientDAO extends BaseDAO<Patient> {
}
```

---

### 3.2 Bước 2 – Cài đặt hàm mapping ResultSet → Entity

Mỗi DAO **bắt buộc override** `mapResultSet()`.

```java
@Override
protected Patient mapResultSet(ResultSet rs) throws SQLException {
    Patient p = new Patient();
    p.setId(rs.getInt("id"));
    p.setPatientName(rs.getString("patient_name"));
    p.setGender(rs.getString("gender"));
    p.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
    p.setPhone(rs.getString("phone"));
    p.setAddress(rs.getString("address"));
    p.setStatus(PatientStatus.valueOf(rs.getString("status")));
    return p;
}
```

---

### 3.3 Bước 3 – Viết các hàm CRUD cơ bản

#### a) Thêm (INSERT)

```java
public boolean insert(Patient patient) {
    String sql = """
        INSERT INTO patients (patient_name, gender, date_of_birth, phone, address, status)
        VALUES (?, ?, ?, ?, ?, ?)
    """;
    return executeUpdate(
        sql,
        patient.getPatientName(),
        patient.getGender(),
        patient.getDateOfBirth(),
        patient.getPhone(),
        patient.getAddress(),
        patient.getStatus().name()
    );
}
```

---

#### b) Cập nhật (UPDATE)

```java
public boolean update(Patient patient) {
    String sql = """
        UPDATE patients
        SET patient_name=?, gender=?, date_of_birth=?, phone=?, address=?, status=?
        WHERE id=? AND is_deleted=0
    """;
    return executeUpdate(
        sql,
        patient.getPatientName(),
        patient.getGender(),
        patient.getDateOfBirth(),
        patient.getPhone(),
        patient.getAddress(),
        patient.getStatus().name(),
        patient.getId()
    );
}
```

---

#### c) Xóa logic (SOFT DELETE)

```java
public boolean deleteById(int id) {
    return executeUpdate(
        "UPDATE patients SET is_deleted=1 WHERE id=?",
        id
    );
}
```

📌 **Không dùng `DELETE FROM` trong toàn bộ dự án**

---

### 3.4 Bước 4 – Truy vấn SELECT

#### a) Tìm theo ID

```java
public Patient findById(int id) {
    return executeQuerySingle(
        "SELECT * FROM patients WHERE id=? AND is_deleted=0",
        id
    );
}
```

---

#### b) Lấy danh sách

```java
public List<Patient> findAll() {
    return executeQuery(
        "SELECT * FROM patients WHERE is_deleted=0"
    );
}
```

---

## 4. Nguyên tắc bắt buộc trong DAO

- ❌ DAO không gọi GUI

- ❌ DAO không xử lý nghiệp vụ

- ❌ DAO không validate dữ liệu

- ❌ DAO không giữ Connection / ResultSet bên ngoài

- ✅ Mỗi bảng DB tương ứng **1 DAO**

- ✅ Mọi DAO **bắt buộc kế thừa BaseDAO**

- ✅ DAO chỉ trả `Entity` hoặc `List<Entity>`

- ✅ Mọi thao tác DB đều thông qua BaseDAO

---

## 5. Kết luận

- **BaseDAO**
  → Quản lý JDBC, tài nguyên, logic dùng chung

- **DAO**
  → SQL + mapping Entity

- **BUS**
  → Nghiệp vụ, điều phối nhiều DAO

Tuân thủ tài liệu này sẽ giúp:

- Code đồng nhất
- Dễ review
- Dễ mở rộng
- Phù hợp đồ án và dự án thực tế

---

**Tài liệu này là chuẩn kỹ thuật chính thức cho toàn bộ dự án.**
