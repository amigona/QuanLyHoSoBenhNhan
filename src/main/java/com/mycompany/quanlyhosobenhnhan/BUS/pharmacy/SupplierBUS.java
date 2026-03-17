package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.SupplierDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;

public class SupplierBUS {

    private final SupplierDAO supplierDAO = new SupplierDAO();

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
            throw new ValidationException("Supplier ID is required");
        }

        validateSupplier(s, false);

        return supplierDAO.update(s);
    }

    public boolean delete(int id) {
        return supplierDAO.deleteById(id);
    }

    private void validateSupplier(Supplier s, boolean isInsert) throws ValidationException {

        if (s.getSupplierName() == null || s.getSupplierName().isEmpty()) {
            throw new ValidationException("Supplier name is required");
        }

        if (s.getSupplierName().length() < 3) {
            throw new ValidationException("Supplier name must be at least 3 characters long");
        }

        if (s.getPhone() == null || s.getPhone().isEmpty()) {
            throw new ValidationException("Phone is required");
        }

        if (!s.getPhone().matches("^0\\d{9}$")) {
            throw new ValidationException("Phone must start with 0 followed by exactly 9 digits (e.g. 0123456789)");
        }

        if (s.getAddress() == null || s.getAddress().isEmpty()) {
            throw new ValidationException("Address is required");
        }

        // ===== unique supplier_name =====
        Supplier exist = supplierDAO.findBySupplierName(s.getSupplierName());

        if (exist != null) {
            if (isInsert || exist.getId() != s.getId()) {
                throw new ValidationException("Supplier name already exists");
            }
        }
    }
}
