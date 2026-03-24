package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.ImportReceiptDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.ImportReceiptDetailDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.MedicineBatchDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.ImportReceipt;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.ImportReceiptDetail;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.MedicineBatch;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class InventoryBUS {

    private final ImportReceiptDAO importReceiptDAO = new ImportReceiptDAO();
    private final ImportReceiptDetailDAO importReceiptDetailDAO = new ImportReceiptDetailDAO();
    private final MedicineBatchDAO medicineBatchDAO = new MedicineBatchDAO();

    public boolean createImportReceipt(ImportReceipt receipt, List<ImportReceiptDetail> details) throws ValidationException {
        if (details == null || details.isEmpty()) {
            throw new ValidationException("Phiếu nhập phải có ít nhất 1 loại thuốc.");
        }
        if (receipt.getSupplierId() <= 0) {
            throw new ValidationException("Vui lòng chọn nhà cung cấp.");
        }
        if (receipt.getImportDate() == null) {
            throw new ValidationException("Ngày nhập không hợp lệ.");
        }

        // 1. Tạo phiếu nhập tổng (ImportReceipt)
        Long receiptId = importReceiptDAO.insertAndReturnId(receipt);
        if (receiptId == null || receiptId <= 0) {
            throw new ValidationException("Lỗi khi tạo phiếu nhập tổng.");
        }

        // 2. Lưu chi tiết phiếu nhập và cập nhật/tạo lô thuốc tương ứng
        for (ImportReceiptDetail detail : details) {
            detail.setImportReceiptId(receiptId.intValue());
            importReceiptDetailDAO.insert(detail);

            // Kiểm tra xem lô thuốc này (theo mã thuốc và mã lô) đã tồn tại trong kho chưa
            MedicineBatch existingBatch = medicineBatchDAO.findByMedicineIdAndBatchNumber(
                    detail.getMedicineId(), detail.getBatchNumber());

            if (existingBatch != null) {
                // Nếu lô đã tồn tại, cộng dồn số lượng
                int newQuantity = existingBatch.getQuantity() + detail.getQuantity();
                medicineBatchDAO.updateQuantity(existingBatch.getId(), newQuantity);
            } else {
                // Nếu lô chưa tồn tại, khởi tạo lô mới
                MedicineBatch newBatch = new MedicineBatch();
                newBatch.setMedicineId(detail.getMedicineId());
                newBatch.setBatchNumber(detail.getBatchNumber());
                newBatch.setExpiryDate(detail.getExpiryDate());
                newBatch.setQuantity(detail.getQuantity());
                newBatch.setReservedQuantity(0);
                newBatch.setImportPrice(detail.getImportPrice());
                medicineBatchDAO.insert(newBatch);
            }
        }
        return true;
    }

    public List<ImportReceipt> getAllReceipts() {
        return importReceiptDAO.findAll();
    }

    public List<ImportReceiptDetail> getReceiptDetails(int receiptId) {
        return importReceiptDetailDAO.findByImportReceiptId(receiptId);
    }

    public boolean deleteImportReceipt(int receiptId) throws ValidationException {
        List<ImportReceiptDetail> details = importReceiptDetailDAO.findByImportReceiptId(receiptId);
        
        // 1. Kiểm tra an toàn: Đảm bảo lô thuốc này chưa bị xuất bán hoặc kê đơn
        for (ImportReceiptDetail detail : details) {
            MedicineBatch batch = medicineBatchDAO.findByMedicineIdAndBatchNumber(detail.getMedicineId(), detail.getBatchNumber());
            if (batch != null) {
                int newQuantity = batch.getQuantity() - detail.getQuantity();
                // Nếu sau khi trừ đi số lượng của phiếu nhập này mà tồn kho nhỏ hơn số thuốc đang được giữ (kê đơn chưa bán) hoặc bị âm -> Lỗi
                if (newQuantity < batch.getReservedQuantity() || newQuantity < 0) {
                    throw new ValidationException("Mã lô '" + detail.getBatchNumber() + "' đã được kê đơn hoặc xuất bán. Không thể hủy phiếu nhập này!");
                }
            }
        }

        // 2. Thực hiện xóa và trừ tồn kho
        for (ImportReceiptDetail detail : details) {
            MedicineBatch batch = medicineBatchDAO.findByMedicineIdAndBatchNumber(detail.getMedicineId(), detail.getBatchNumber());
            if (batch != null) {
                int newQuantity = batch.getQuantity() - detail.getQuantity();
                if (newQuantity == 0 && batch.getReservedQuantity() == 0) {
                    medicineBatchDAO.deleteById(batch.getId()); // Nếu trừ đi bằng 0 thì xóa luôn lô đó khỏi kho
                } else {
                    medicineBatchDAO.updateQuantity(batch.getId(), newQuantity); // Trừ ngược số lượng
                }
            }
        }
        
        importReceiptDetailDAO.deleteByImportReceiptId(receiptId);
        return importReceiptDAO.deleteById(receiptId);
    }
}