# Kế Hoạch Hoàn Thiện Module Quản Lý Nhà Cung Cấp (Supplier)

Dưới đây là danh sách chi tiết những việc cần làm, cần cung cấp, chỉnh sửa và thêm mới để module `Supplier` tuân thủ đúng kiến trúc (CRUD.md) và hoàn thiện chức năng (quản lý trạng thái).

## 1. Bảng Tổng Hợp Công Việc

| Giai đoạn | Hành động | Đối tượng / File | Chi tiết |
| :--- | :--- | :--- | :--- |
| **1. Chuẩn bị** | **Cần cung cấp** | Cấu trúc DB bảng `suppliers` | File `DatabaseInitializer.java` hoặc file `.sql` để biết chính xác các cột hiện có và thêm cột `status`. |
| **2. Cấu trúc** | **Cần thêm** | `Supplier.java`, `SupplierDTO.java` | Thêm thuộc tính `SupplierStatus status` và các getter/setter tương ứng. |
| **3. Truy cập DL** | **Cần chỉnh sửa** | `SupplierDAO.java` | 1. Bỏ `SELECT *` thay bằng tên cột cụ thể.<br>2. Bỏ các hàm trả về DTO (`findAllDTO`, `searchDTO`).<br>3. Thêm/Cập nhật cột `status` trong các câu lệnh SQL INSERT, UPDATE. |
| **4. Nghiệp vụ** | **Cần chỉnh sửa** | `SupplierBUS.java` | 1. Bổ sung hàm chuyển đổi (mapping) từ `List<Supplier>` sang `List<SupplierDTO>`.<br>2. Gọi DAO lấy Entity rồi map sang DTO trả về cho GUI.<br>3. Bổ sung validate cho `status`. |
| **5. Giao diện** | **Cần chỉnh sửa** | `SupplierGUI.java` | 1. Thêm ComboBox Trạng thái (ACTIVE/INACTIVE) ở form thông tin.<br>2. Thêm cột Trạng thái vào bảng JTable.<br>3. Thêm filter theo trạng thái ở phần Tìm kiếm. |

---

## 2. Danh sách Prompt chi tiết

Bạn hãy copy từng prompt dưới đây (theo thứ tự) và gửi cho tôi để chúng ta tiến hành sửa từng bước một cách an toàn và dễ kiểm soát nhất.

### 📝 Lần 1: Cung cấp Database Schema
**Mục đích:** Để tôi biết chính xác DB đang có gì và viết câu lệnh ALTER TABLE (nếu cần) hoặc SQL chính xác cho DAO.
> **Prompt 1:**
> "Đây là cấu trúc của bảng `suppliers` trong file khởi tạo DB của tôi:
> [Hãy dán code tạo bảng suppliers hoặc file DatabaseInitializer.java của bạn vào đây]
> Hãy xem xét cấu trúc này và cho tôi biết cần cập nhật Database như thế nào để hỗ trợ cột `status`. Sau đó, hãy tiến hành cập nhật file `Supplier.java` và `SupplierDTO.java` để thêm thuộc tính trạng thái nhé."

### 📝 Lần 2: Refactor DAO (Lớp Truy cập dữ liệu)
**Mục đích:** Xóa bỏ sự phụ thuộc vào DTO trong DAO, tuân thủ tuyệt đối tài liệu `CRUD.md`.
> **Prompt 2:**
> "Tiếp theo, hãy refactor toàn bộ file `SupplierDAO.java`. Yêu cầu:
> 1. Tuyệt đối không trả về `SupplierDTO`, chỉ trả về `Supplier` (Entity).
> 2. Loại bỏ toàn bộ `SELECT *`, thay bằng danh sách cột tường minh.
> 3. Cập nhật các câu lệnh SQL (INSERT, UPDATE, SELECT) để bao gồm cột `status` mới.
> Hãy đưa ra mã nguồn hoàn chỉnh cho file DAO này."

### 📝 Lần 3: Refactor BUS (Lớp Nghiệp vụ)
**Mục đích:** Đẩy logic chuyển đổi Entity -> DTO lên BUS, thêm logic validate.
> **Prompt 3:**
> "File DAO đã xong. Bây giờ hãy refactor `SupplierBUS.java`. Yêu cầu:
> 1. Viết một hàm private để map từ `Supplier` sang `SupplierDTO`.
> 2. Sửa lại các hàm `getAllDTO()` và `searchDTO()` để gọi DAO lấy danh sách Entity, sau đó map sang DTO.
> 3. Cập nhật hàm `validateSupplier` để đảm bảo `status` hợp lệ (không null).
> Hãy cung cấp mã nguồn hoàn chỉnh của BUS."

### 📝 Lần 4: Refactor GUI (Lớp Giao diện)
**Mục đích:** Thể hiện các thay đổi ra màn hình cho người dùng tương tác.
> **Prompt 4:**
> "Tuyệt vời, cuối cùng hãy cập nhật file `SupplierGUI.java`. Yêu cầu:
> 1. Thêm `JComboBox<SupplierStatus>` vào phần 'Thông tin nhà cung cấp' để người dùng có thể chọn ACTIVE hoặc INACTIVE.
> 2. Thêm cột 'Trạng thái' vào JTable và hiển thị trạng thái tương ứng.
> 3. Cập nhật các hàm `insert()`, `update()`, `loadSelectedRow()`, `reset()` để xử lý trường trạng thái này.
> Hãy cung cấp bản cập nhật hoàn chỉnh cho file GUI."