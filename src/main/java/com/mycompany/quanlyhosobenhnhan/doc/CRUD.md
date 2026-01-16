# CHUẨN DAO – QUY ƯỚC VIẾT CRUD DÙNG CHUNG

Tài liệu này dùng để **thống nhất cách viết DAO** trong toàn bộ dự án.
Mục tiêu: mọi lớp DAO có cấu trúc, cách làm **giống nhau**, chỉ khác **Entity và SQL**.

---

## I. NGUYÊN TẮC CỐT LÕI CỦA DAO

DAO **CHỈ LÀM VIỆC VỚI DATA THÔ**.

DAO **KHÔNG**:

- Xử lý nghiệp vụ
- Kiểm tra trạng thái logic (ACTIVE / INACTIVE / quyền)
- Quyết định đúng – sai
- Gọi GUI

DAO **CHỈ**:

- Thực thi SQL
- Map dữ liệu DB → Entity
- Trả kết quả cho BUS

👉 DAO càng "ngu" thì kiến trúc càng sạch.

---

## II. CẤU TRÚC CHUẨN CỦA 1 DAO

Mỗi DAO phải:

- Kế thừa `BaseDAO`
- Có constructor rỗng
- Không dùng static method cho CRUD

Ví dụ tên file:

- `PatientDAO`
- `DoctorDAO`
- `MedicineDAO`

---

## III. DANH SÁCH CHỨC NĂNG CRUD CHUẨN (BẮT BUỘC)

Mỗi DAO **tối thiểu** phải có các hàm sau. Các ví dụ bên dưới dùng **Entity giả định `Patient`** để thành viên có thể áp dụng tương tự cho mọi DAO khác.

---

### 1. Thêm mới (INSERT)

**Chức năng**

- Ghi 1 bản ghi mới vào DB
- Không kiểm tra logic

**Chuẩn method**

```java
public boolean insert(Patient patient)
```

**Ví dụ code**

```java
public boolean insert(Patient patient) {
    String sql = "INSERT INTO patient (patient_name, gender, phone, is_deleted) VALUES (?, ?, ?, false)";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setString(1, patient.getPatientName());
        ps.setString(2, patient.getGender());
        ps.setString(3, patient.getPhone());
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
```

---

### 2. Cập nhật (UPDATE)

**Chức năng**

- Cập nhật dữ liệu theo khóa chính

**Chuẩn method**

```java
public boolean update(Patient patient)
```

**Ví dụ code**

```java
public boolean update(Patient patient) {
    String sql = "UPDATE patient SET patient_name = ?, gender = ?, phone = ? WHERE patient_id = ?";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setString(1, patient.getPatientName());
        ps.setString(2, patient.getGender());
        ps.setString(3, patient.getPhone());
        ps.setInt(4, patient.getPatientId());
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
```

---

### 3. Xóa mềm (SOFT DELETE)

**Chức năng**

- Đánh dấu bản ghi đã xóa

**Chuẩn method**

```java
public boolean softDelete(int id)
```

**Ví dụ code**

```java
public boolean softDelete(int id) {
    String sql = "UPDATE patient SET is_deleted = true, deleted_at = NOW() WHERE patient_id = ?";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setInt(1, id);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
```

---

### 4. Tìm theo ID

**Chức năng**

- Lấy 1 bản ghi theo khóa chính

**Chuẩn method**

```java
public Patient findById(int id)
```

**Ví dụ code**

```java
public Patient findById(int id) {
    String sql = "SELECT patient_id, patient_name, gender, phone FROM patient WHERE patient_id = ? AND is_deleted = false";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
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

### 5. Lấy danh sách (SELECT ALL)

**Chức năng**

- Lấy danh sách bản ghi chưa bị xóa

**Chuẩn method**

```java
public List<Patient> findAll()
```

**Ví dụ code**

```java
public List<Patient> findAll() {
    List<Patient> list = new ArrayList<>();
    String sql = "SELECT patient_id, patient_name, gender, phone FROM patient WHERE is_deleted = false";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ResultSet rs = ps.executeQuery();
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

## IV. QUY ƯỚC SQL CHUNG

- **Không dùng `SELECT *`**
- Ghi rõ từng cột
- Dùng `PreparedStatement`
- Không hard-code giá trị nghiệp vụ

---

## V. MAP RESULTSET → ENTITY

- Mỗi DAO phải có **private method** map dữ liệu
- Không map DTO trong DAO

Ví dụ tên hàm:

- `mapRow(ResultSet rs)`

---

## VI. NHỮNG VIỆC DAO TUYỆT ĐỐI KHÔNG ĐƯỢC LÀM

- Kiểm tra trạng thái enum
- Kiểm tra quyền người dùng
- Gộp nhiều nghiệp vụ vào 1 hàm
- Trả dữ liệu dạng DTO

---

## VII. TRÁCH NHIỆM BUS (ĐỂ SO SÁNH)

BUS sẽ:

- Kiểm tra dữ liệu đầu vào
- Kiểm tra logic nghiệp vụ
- Quyết định gọi DAO hay không
- Gọi **nhiều DAO nếu cần**

DAO **chỉ phục vụ BUS**.

---

## VIII. KẾT LUẬN

- File này là **chuẩn DAO dùng chung cho toàn nhóm**
- Mọi DAO mới phải tuân thủ
- Nếu DAO nào khác chuẩn → phải refactor

👉 Nhờ chuẩn này, các thành viên có thể **viết DAO song song mà không lệch kiến trúc**.
