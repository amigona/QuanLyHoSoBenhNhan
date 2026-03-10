package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import DAO.MedicineDAO;
import Entity.Medicine;

import java.util.List;

public class MedicineBUS {

    private final MedicineDAO medicineDAO = new MedicineDAO();

    // Lấy tất cả thuốc
    public List<Medicine> getAllMedicines() {
        return medicineDAO.findAll();
    }

    // Lấy theo ID
    public Medicine getMedicineById(int id) {
        return medicineDAO.findById(id);
    }

    // Thêm thuốc
    public boolean addMedicine(Medicine m) {
        return medicineDAO.insert(m);
    }

    // Cập nhật thuốc
    public boolean updateMedicine(Medicine m) {
        return medicineDAO.update(m);
    }

    // Xóa thuốc
    public boolean deleteMedicine(int id) {
        return medicineDAO.deleteById(id);
    }
}

