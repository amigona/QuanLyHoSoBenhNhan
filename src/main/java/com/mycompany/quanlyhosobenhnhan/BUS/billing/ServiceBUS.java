package com.mycompany.quanlyhosobenhnhan.BUS.billing;

import java.math.BigDecimal;
import java.util.List;

import com.mycompany.quanlyhosobenhnhan.DAO.billing.ServiceDAO;
import com.mycompany.quanlyhosobenhnhan.DTO.ServiceDTO;
import com.mycompany.quanlyhosobenhnhan.Entity.billing.Service;
import com.mycompany.quanlyhosobenhnhan.enums.ServiceStatus;
import com.mycompany.quanlyhosobenhnhan.util.ValidationException;
import com.mycompany.quanlyhosobenhnhan.util.ValidationUtil;

public class ServiceBUS {

    private final ServiceDAO serviceDAO = new ServiceDAO();

    public List<ServiceDTO> getAllDTO() {
        return serviceDAO.findAllDTO();
    }

    public List<ServiceDTO> searchDTO(String keyword, ServiceStatus status) {
        return serviceDAO.searchDTO(keyword, status);
    }

    public List<Service> getAll() {
        return serviceDAO.findAll();
    }

    public Service getById(int id) {
        return serviceDAO.findById(id);
    }

    public boolean insert(Service service) throws ValidationException {
        validateService(service, true);
        return serviceDAO.insert(service);
    }

    public boolean update(Service service) throws ValidationException {
        if (service.getId() == 0) {
            throw new ValidationException("ID dịch vụ là bắt buộc");
        }
        validateService(service, false);
        return serviceDAO.update(service);
    }

    public boolean delete(int id) {
        return serviceDAO.deleteById(id);
    }

    private void validateService(Service service, boolean isInsert) throws ValidationException {
        String serviceName = ValidationUtil.requireMinLength(
                service.getServiceName(),
                3,
                "Tên dịch vụ phải có ít nhất 3 ký tự");
        service.setServiceName(serviceName);

        BigDecimal price = service.getPrice();
        if (price == null) {
            throw new ValidationException("Giá dịch vụ không được để trống");
        }
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Giá dịch vụ phải lớn hơn 0");
        }

        if (service.getDescription() == null || service.getDescription().trim().isEmpty()) {
            service.setDescription("");
        } else {
            service.setDescription(service.getDescription().trim());
        }

        if (service.getStatus() == null) {
            throw new ValidationException("Trạng thái phải được chọn cụ thể, không được chọn ALL");
        }

        Service exist = serviceDAO.findByServiceName(serviceName);
        if (exist != null && (isInsert || exist.getId() != service.getId())) {
            throw new ValidationException("Tên dịch vụ đã tồn tại");
        }
    }
}
