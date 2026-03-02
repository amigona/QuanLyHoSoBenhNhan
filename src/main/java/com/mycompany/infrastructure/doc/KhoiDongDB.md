# Khởi động cơ sở dữ liệu

Khi bạn clone dự án lần đầu về máy, trước khi chạy ứng dụng bạn cần chuẩn bị cơ sở dữ liệu. Các bước thực hiện như sau:

1. **Tạo file database**
   - Trong MySQL, tạo một cơ sở dữ liệu SQL có tên `quanlyhosobenhnhan`.

2. **Khởi tạo cấu trúc và dữ liệu mẫu**
   - Mở project bằng IDE (IntelliJ, Eclipse, v.v.).
   - Chạy lớp `com.mycompany.infrastructure.DatabaseInitializer`.
   - Lớp này sẽ tự động tạo các bảng cần thiết và chèn một số dữ liệu mẫu vào cơ sở dữ liệu.

3. **Reset dữ liệu mẫu**
   - Nếu muốn khởi động lại dữ liệu mẫu (ví dụ sau khi bạn đã thay đổi, xóa dữ liệu, v.v.), chạy lớp `com.mycompany.infrastructure.DatabaseReset`.
   - Lớp này sẽ xoá các dữ liệu hiện có và chèn lại dữ liệu mẫu tiêu chuẩn.

> Lưu ý: DatabaseInitializer chỉ thực hiện một lần khi database còn trống. Nếu bạn đã có dữ liệu và muốn trả về trạng thái mẫu mới, sử dụng bước tiếp theo.
