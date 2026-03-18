package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.SupplierDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.SupplierDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;
import com.mycompany.quanlyhosobenhnhan.util.ValidationUtil;

public class SupplierBUS {

    private final SupplierDAO supplierDAO = new SupplierDAO();

    // =====================================================
    // ===================== DTO (UI) =======================
    // =====================================================

    public List<SupplierDTO> getAllDTO() {
        return supplierDAO.findAllDTO();
    }

    public List<SupplierDTO> searchDTO(String keyword) {
        return supplierDAO.searchDTO(keyword);
    }

    // =====================================================
    // ===================== GET ============================
    // =====================================================

    public List<Supplier> getAll() {
        return supplierDAO.findAll();
    }

    public Supplier getById(int id) {
        return supplierDAO.findById(id);
    }

    public Supplier getBySupplierName(String supplierName) {
        return supplierDAO.findBySupplierName(supplierName);
    }

    // =====================================================
    // ===================== INSERT =========================
    // =====================================================

    public boolean insert(Supplier s) throws ValidationException {

        validateSupplier(s, true);

        return supplierDAO.insert(s);
    }

    public boolean update(Supplier s) throws ValidationException {

        if (s.getId() == 0) {
            throw new ValidationException("ID nhà cung cấp là bắt buộc");
        }

        validateSupplier(s, false);

        return supplierDAO.update(s);
    }

    public boolean delete(int id) {
        return supplierDAO.deleteById(id);
    }

    private void validateSupplier(Supplier s, boolean isInsert) throws ValidationException {
        String supplierName = ValidationUtil.requireMinLength(
                s.getSupplierName(),
                3,
                "Tên nhà cung cấp phải có ít nhất 3 ký tự");
        String phone = ValidationUtil.validatePhone(s.getPhone());
        String address = ValidationUtil.requireTrimmed(s.getAddress(), "Địa chỉ không được để trống");
        s.setSupplierName(supplierName);
        s.setPhone(phone);
        s.setAddress(address);

        // ===== unique supplier_name =====
        Supplier exist = supplierDAO.findBySupplierName(supplierName);

        if (exist != null) {
            if (isInsert || exist.getId() != s.getId()) {
                throw new ValidationException("Tên nhà cung cấp đã tồn tại");
            }
        }
    }
}
