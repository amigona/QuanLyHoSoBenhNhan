package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.MedicineBatchDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.MedicineBatch;

import java.util.List;

public class MedicineBatchBUS {

    private final MedicineBatchDAO batchDAO = new MedicineBatchDAO();

    // =====================================================
    // FIND
    // =====================================================

    public MedicineBatch getBatchById(int id) {
        return batchDAO.findById(id);
    }

    public List<MedicineBatch> getBatchesByMedicine(int medicineId) {
        return batchDAO.findByMedicineId(medicineId);
    }

    public List<MedicineBatch> getAllBatches() {
        return batchDAO.findAll();
    }

    public List<MedicineBatch> searchBatch(
        Integer medicineId,
        String batchNumber,
        String status
    ){
        return batchDAO.searchBatch(medicineId,batchNumber,status);
    }

    // FEFO - lấy tất cả batch còn thuốc
    public List<MedicineBatch> getAvailableBatches(int medicineId) {
        return batchDAO.findAvailableByMedicineId(medicineId);
    }

    // =====================================================
    // INVENTORY WORKFLOW
    // =====================================================

    // giữ thuốc cho toa
    public boolean reserveMedicine(int batchId, int quantity) {

        if (quantity <= 0) {
            return false;
        }

        return batchDAO.reserveMedicine(batchId, quantity);
    }

    // trả thuốc về kho
    public boolean releaseMedicine(int batchId, int quantity) {

        if (quantity <= 0) {
            return false;
        }

        return batchDAO.releaseMedicine(batchId, quantity);
    }

    // phát thuốc cho bệnh nhân
    public boolean dispenseMedicine(int batchId, int quantity) {

        if (quantity <= 0) {
            return false;
        }

        return batchDAO.dispenseMedicine(batchId, quantity);
    }

    // =====================================================
    // BUSINESS LOGIC (ADDED)
    // =====================================================

    // 1️⃣ tính số thuốc còn có thể dùng trong batch
    public int getAvailableQuantity(MedicineBatch batch) {

        if (batch == null) {
            return 0;
        }

        return batch.getQuantity() - batch.getReservedQuantity();
    }

    // 2️⃣ lấy batch gần hết hạn nhất (FEFO)
    public MedicineBatch getFirstAvailableBatch(int medicineId) {

        List<MedicineBatch> batches = getAvailableBatches(medicineId);

        if (batches == null || batches.isEmpty()) {
            return null;
        }

        return batches.get(0);
    }

    // 3️⃣ kiểm tra kho có đủ thuốc không
    public boolean hasEnoughMedicine(int medicineId, int quantity) {

        if (quantity <= 0) {
            return false;
        }

        List<MedicineBatch> batches = getAvailableBatches(medicineId);

        int total = 0;

        for (MedicineBatch batch : batches) {
            total += getAvailableQuantity(batch);
        }

        return total >= quantity;
    }

}