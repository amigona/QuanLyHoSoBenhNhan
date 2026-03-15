# Batch Workflow trong Hệ Thống Quản Lý Thuốc

## 1. Khái niệm Batch

Batch (lô thuốc) là một nhóm thuốc được sản xuất và nhập kho cùng một thời điểm từ nhà cung cấp.

Một loại thuốc có thể có **nhiều batch khác nhau**, mỗi batch có các thông tin riêng:

* ngày sản xuất
* hạn sử dụng
* giá nhập
* số lượng

Việc quản lý theo batch giúp:

* kiểm soát hạn sử dụng
* bán thuốc theo nguyên tắc **FEFO (First Expired First Out)**
* truy xuất nguồn gốc khi có vấn đề chất lượng

---

# 2. Các Entity liên quan đến Batch

Chuỗi quan hệ dữ liệu:

```
Supplier
   │
   ▼
MedicineImportReceipt
   │
   ▼
MedicineImportDetail
   │
   ▼
Batch
   │
   ▼
PrescriptionDetail
```

Ý nghĩa:

| Entity                | Vai trò                         |
| --------------------- | ------------------------------- |
| Supplier              | nhà cung cấp thuốc              |
| MedicineImportReceipt | phiếu nhập thuốc                |
| MedicineImportDetail  | chi tiết thuốc trong phiếu nhập |
| Batch                 | lô thuốc thực tế trong kho      |
| Prescription          | toa thuốc bác sĩ kê             |
| PrescriptionDetail    | chi tiết thuốc trong toa        |

---

# 3. Ví dụ dữ liệu Batch

Một thuốc có nhiều batch khác nhau:

| batchId | medicineId | expiryDate | quantity |
| ------- | ---------- | ---------- | -------- |
| B001    | PARA500    | 2026-01-01 | 100      |
| B002    | PARA500    | 2026-03-01 | 200      |
| B003    | PARA500    | 2026-05-01 | 150      |

---

# 4. Quy trình hoạt động của Batch

Batch đi qua các giai đoạn:

```
Nhập thuốc
   │
   ▼
Batch được tạo
   │
   ▼
Doctor kê toa
   │
   ▼
Batch giữ thuốc (Reservation)
   │
   ▼
Bệnh nhân lấy thuốc
   │
   ▼
Batch giảm số lượng
```

Hoặc:

```
Doctor kê toa
   │
   ▼
Batch giữ thuốc
   │
   ▼
3 ngày không lấy thuốc
   │
   ▼
Toa hết hạn
   │
   ▼
Thuốc trả về kho
```

---

# 5. Quy trình nhập thuốc

## Bước 1: Tạo phiếu nhập

Entity:

```
MedicineImportReceipt
```

Ví dụ:

| receiptId | supplier   | date       |
| --------- | ---------- | ---------- |
| IMP001    | ABC Pharma | 2025-03-01 |

---

## Bước 2: Chi tiết phiếu nhập

Một phiếu nhập có thể chứa **nhiều batch**.

Ví dụ:

| receiptId | medicine    | batch | quantity | expiry     |
| --------- | ----------- | ----- | -------- | ---------- |
| IMP001    | Paracetamol | B001  | 100      | 2026-01-01 |
| IMP001    | Paracetamol | B002  | 200      | 2026-03-01 |

Sau khi xác nhận phiếu nhập, các batch được tạo trong kho.

---

# 6. Quy tắc bán thuốc

Hệ thống bán thuốc theo nguyên tắc:

```
FEFO
First Expired First Out
```

Batch gần hết hạn sẽ được bán trước.

Ví dụ:

| Batch | Expiry     |
| ----- | ---------- |
| B001  | 2026-01-01 |
| B002  | 2026-03-01 |

Hệ thống sẽ chọn **B001 trước**.

---

# 7. Quy trình kê toa

## Bước 1: bác sĩ tạo toa

```
Prescription
```

Ví dụ:

| prescriptionId | patient      | date       |
| -------------- | ------------ | ---------- |
| RX001          | Nguyen Van A | 2025-03-10 |

---

## Bước 2: chi tiết toa thuốc

```
PrescriptionDetail
```

Ví dụ:

| prescriptionId | medicine    | batch | quantity |
| -------------- | ----------- | ----- | -------- |
| RX001          | Paracetamol | B001  | 30       |

Hệ thống giữ thuốc từ batch.

---

# 8. Reservation (giữ thuốc)

Khi toa được kê:

```
status = RESERVED
```

Ví dụ tồn kho ban đầu:

| batch | quantity |
| ----- | -------- |
| B001  | 100      |

Sau khi giữ thuốc:

| batch | quantity | reserved |
| ----- | -------- | -------- |
| B001  | 100      | 30       |

---

# 9. Quy tắc hết hạn toa

Toa thuốc có hiệu lực **3 ngày**.

Ví dụ:

| createdDate | expireDate |
| ----------- | ---------- |
| 10/03       | 13/03      |

Nếu bệnh nhân không lấy thuốc trước ngày 13/03:

```
status = EXPIRED
```

Thuốc được trả về kho.

---

# 10. Các trạng thái của Prescription

Enum:

```
RESERVED
DISPENSED
EXPIRED
CANCELLED
```

Ý nghĩa:

| Status    | Ý nghĩa                   |
| --------- | ------------------------- |
| RESERVED  | toa vừa được kê           |
| DISPENSED | bệnh nhân đã lấy thuốc    |
| EXPIRED   | quá 3 ngày chưa lấy thuốc |
| CANCELLED | toa bị hủy                |

---

# 11. Trạng thái của Import Receipt

Enum:

```
DRAFT
CONFIRMED
CANCELLED
```

| Status    | Ý nghĩa             |
| --------- | ------------------- |
| DRAFT     | đang tạo phiếu nhập |
| CONFIRMED | đã nhập kho         |
| CANCELLED | phiếu nhập bị hủy   |

---

# 12. Các trường hợp hoạt động

## Trường hợp 1: bán thuốc bình thường

```
Doctor kê toa
      │
      ▼
RESERVED
      │
      ▼
Bệnh nhân lấy thuốc
      │
      ▼
DISPENSED
```

Batch giảm số lượng.

---

## Trường hợp 2: toa hết hạn

```
Doctor kê toa
      │
      ▼
RESERVED
      │
      ▼
3 ngày không lấy thuốc
      │
      ▼
EXPIRED
```

Thuốc trả về kho.

---

## Trường hợp 3: toa bị hủy

```
Doctor kê toa
      │
      ▼
RESERVED
      │
      ▼
Doctor phát hiện kê sai
      │
      ▼
CANCELLED
```

Thuốc trả về kho.

---

# 13. Thiết kế database tối giản

Các bảng chính của hệ thống:

```
Supplier
Medicine

MedicineImportReceipt
MedicineImportDetail

Batch

Prescription
PrescriptionDetail
```

Tổng cộng **7 bảng chính**.

---

# 14. Các điểm quan trọng cần thiết kế đúng

1. PrescriptionDetail phải liên kết Batch

```
PrescriptionDetail
   → batchId
```

Nếu không sẽ không biết thuốc lấy từ lô nào.

---

2. Batch phải có expiryDate

Để bán theo FEFO.

---

3. Không trừ kho trực tiếp từ Medicine

Kho phải quản lý theo:

```
Batch
```

---

# 15. Các thành phần có thể bỏ

Để hệ thống đơn giản hơn có thể bỏ:

```
BatchStatus
InventoryTransaction
InventoryHistory
```

Vì không ảnh hưởng trực tiếp tới luồng chính.

---

# 16. Tổng kết

Batch là trung tâm của hệ thống quản lý thuốc.

Batch giúp:

* kiểm soát hạn sử dụng
* bán thuốc đúng lô
* truy xuất nguồn gốc

Luồng hoạt động chính:

```
Nhập thuốc
   │
   ▼
Batch được tạo
   │
   ▼
Doctor kê toa
   │
   ▼
Batch giữ thuốc
   │
   ▼
Bệnh nhân lấy thuốc
   │
   ▼
Batch giảm số lượng
```

Hoặc:

```
Doctor kê toa
   │
   ▼
Batch giữ thuốc
   │
   ▼
3 ngày không lấy thuốc
   │
   ▼
Toa hết hạn
   │
   ▼
Thuốc trả về kho
```
