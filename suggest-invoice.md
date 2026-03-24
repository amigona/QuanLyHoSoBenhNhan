# Đánh giá và Đề xuất hoàn thiện Module Hóa Đơn (Invoice)

Sau khi kiểm tra các file liên quan đến Module Invoice, dưới đây là đánh giá hiện trạng và các bước bạn cần làm để module này thực sự hoạt động và kết nối được với toàn hệ thống.

## 1. Hiện trạng các file
- **Entity & DAO (`Invoice`, `InvoiceItem`, `InvoiceDAO`, `InvoiceItemDAO`):** Đã code rất chuẩn, bám sát cấu trúc CSDL và kế thừa `BaseDAO` đúng quy chuẩn.
- **Enums (`InvoiceStatus`, `InvoiceItemStatus`):** Đã định nghĩa chuẩn (0: UNPAID/PENDING, 1: PAID/COMPLETED).
- **BUS (`InvoiceBUS.java`):** ⚠️ Đang bị comment (ghi chú) toàn bộ nội dung. Code bên trong đang sử dụng các class cũ (ví dụ: `BillingRecords`, `BillingItems` thay vì `Invoice`, `InvoiceItem`). Cần phải viết lại hoàn toàn file này.
- **GUI (`InvoiceGUI.java` & `MedicalRecordInvoiceDialog.java`):** ⚠️ Hiện tại giao diện này chỉ đóng vai trò "Chỉ đọc" (View-only), lấy dữ liệu thông qua `MedicalRecordViewerBUS`. Giao diện này **chưa có chức năng Lập hóa đơn mới** và **chưa có chức năng Nhận tiền thanh toán**.

---

## 2. Những gì cần chỉnh sửa / thêm mới

Để Module Hóa đơn hoàn thiện quy trình (Lễ tân/Thu ngân thu tiền bệnh nhân), bạn cần thực hiện 3 bước sau:

### Bước 1: Mở khóa và Viết lại `InvoiceBUS.java`
- Bỏ comment toàn bộ file.
- Thay thế các Entity cũ `BillingRecords`, `BillingItems` thành `Invoice`, `InvoiceItem`.
- Cập nhật hàm `generateInvoice`: Khi bác sĩ hoàn tất khám (Medical Record = COMPLETED), hệ thống tự động gom **Tiền dịch vụ khám** (từ `MedicalRecordService` nếu có) + **Tiền thuốc** (từ `Prescription`) để tạo thành 1 `Invoice` duy nhất.
- Cập nhật hàm `processPayment`: Chuyển trạng thái Invoice sang `PAID`.

### Bước 2: Nâng cấp `InvoiceGUI.java`
- Chia giao diện thành 2 Tab (giống InventoryGUI): 
  - **Tab 1: Chờ thanh toán:** Hiển thị danh sách các hồ sơ bệnh án đã khám xong nhưng chưa thu tiền. Cho phép chọn 1 hồ sơ, hiển thị chi tiết tiền thuốc + tiền dịch vụ và có nút **"Thanh toán"**.
  - **Tab 2: Lịch sử hóa đơn:** Hiển thị danh sách các hóa đơn đã thanh toán (đây chính là phần giao diện hiện tại bạn đang có).

### Bước 3: Thêm tính năng In Hóa đơn (PDF / Excel)
- Giống như phiếu nhập kho, hóa đơn cần được in ra giấy để đưa cho bệnh nhân. Cần tích hợp tính năng `JTable.print()` vào Tab Lịch sử hóa đơn.

---

## 3. Danh sách Prompt để bạn ra lệnh cho tôi code tiếp

Bạn có thể copy lần lượt các prompt dưới đây gửi lại cho tôi để chúng ta tiến hành từng bước một:

> **Prompt 1 (Refactor BUS):**
> "Hãy giúp tôi viết lại file `InvoiceBUS.java`. Yêu cầu: Sử dụng đúng các Entity `Invoice`, `InvoiceItem` và các DAO hiện tại. Xóa bỏ hoàn toàn code comment cũ. Viết cho tôi hàm lấy danh sách hồ sơ chưa thanh toán, hàm tạo Hóa đơn (tính tổng tiền dịch vụ và tiền thuốc) và hàm xử lý thanh toán (processPayment)."

> **Prompt 2 (Nâng cấp GUI):**
> "Bây giờ hãy nâng cấp `InvoiceGUI.java` thành giao diện 2 Tab: 'Chờ thanh toán' và 'Lịch sử hóa đơn'. Ở Tab 'Chờ thanh toán', hãy lấy danh sách từ `InvoiceBUS` vừa tạo, hiển thị tổng tiền và thêm nút 'Thanh toán' (chuyển status thành PAID)."

> **Prompt 3 (Thêm tính năng In):**
> "Cuối cùng, hãy thêm nút 'In hóa đơn' (ra PDF) và 'Xuất Excel' vào file `MedicalRecordInvoiceDialog.java` hoặc tab 'Lịch sử hóa đơn' để tôi có thể in biên lai cho bệnh nhân."