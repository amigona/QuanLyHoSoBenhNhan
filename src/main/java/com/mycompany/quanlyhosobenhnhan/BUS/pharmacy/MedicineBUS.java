package com.mycompany.quanlyhosobenhnhan.BUS.pharmacy;

import java.math.BigDecimal;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.MedicineBatchDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.pharmacy.MedicineDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.MedicineBatchDTO;
import com.mycompany.quanlyhosobenhnhan.DTO.MedicineDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.pharmacy.Medicine;
import com.mycompany.quanlyhosobenhnhan.enums.MedicineStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;
import com.mycompany.quanlyhosobenhnhan.util.ValidationUtil;

public class MedicineBUS {

    private final MedicineDAO medicineDAO = new MedicineDAO();
    private final MedicineBatchDAO medicineBatchDAO = new MedicineBatchDAO();

    public List<MedicineDTO> getAllDTO() {
        return medicineDAO.findAllDTO();
    }

    public List<MedicineDTO> searchDTO(String keyword, MedicineStatus status) {
        return medicineDAO.searchDTO(keyword, status);
    }

    public List<MedicineBatchDTO> getBatchDTOByMedicineId(int medicineId) {
        return medicineBatchDAO.findDTOByMedicineIdOrderByIdDesc(medicineId);
    }

    public List<Medicine> getAll() {
        return medicineDAO.findAll();
    }

    public Medicine getById(int id) {
        return medicineDAO.findById(id);
    }

    public boolean insert(Medicine medicine) throws ValidationException {
        validateMedicine(medicine, true);
        return medicineDAO.insert(medicine);
    }

    public boolean update(Medicine medicine) throws ValidationException {
        if (medicine.getId() == 0) {
            throw new ValidationException("ID thuốc là bắt buộc");
        }
        validateMedicine(medicine, false);
        return medicineDAO.update(medicine);
    }

    public boolean delete(int id) {
        return medicineDAO.deleteById(id);
    }

    private void validateMedicine(Medicine medicine, boolean isInsert) throws ValidationException {
        String medicineName = ValidationUtil.requireMinLength(
                medicine.getMedicineName(),
                3,
                "Tên thuốc phải có ít nhất 3 ký tự");
        String unit = ValidationUtil.requireTrimmed(medicine.getUnit(), "Đơn vị không được để trống");
        BigDecimal currentPrice = medicine.getCurrentPrice();

        medicine.setMedicineName(medicineName);
        medicine.setUnit(unit);

        if (currentPrice == null) {
            throw new ValidationException("Giá hiện tại không được để trống");
        }
        if (currentPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException("Giá hiện tại không được âm");
        }

        if (medicine.getDescription() == null || medicine.getDescription().trim().isEmpty()) {
            medicine.setDescription("");
        } else {
            medicine.setDescription(medicine.getDescription().trim());
        }

        if (medicine.getStatus() == null) {
            throw new ValidationException("Trạng thái phải được chọn cụ thể, không được chọn ALL");
        }

        Medicine exist = medicineDAO.findByMedicineName(medicineName);
        if (exist != null && (isInsert || exist.getId() != medicine.getId())) {
            throw new ValidationException("Tên thuốc đã tồn tại");
        }
    }
}
