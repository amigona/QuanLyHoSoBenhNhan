package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import com.mycompany.quanlyhosobenhnhan.DAO.SupplierDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Supplier;

import java.util.List;

public class SupplierBUS {

    private final SupplierDAO supplierDAO = new SupplierDAO();

    public List<Supplier> getAllSuppliers() {
        return supplierDAO.findAll();
    }

    public Supplier getSupplierById(int id) {
        return supplierDAO.findById(id);
    }

    public boolean addSupplier(Supplier s) {
        return supplierDAO.insert(s);
    }

    public boolean updateSupplier(Supplier s) {
        return supplierDAO.update(s);
    }

    public boolean deleteSupplier(int id) {
        return supplierDAO.deleteById(id);
    }
}

