package com.mycompany.quanlyhosobenhnhan.BUS.billing;

import java.math.BigDecimal;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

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

    public List<Service> searchByKeyword(String keyword) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim();
        if (normalizedKeyword.isEmpty()) {
            return List.of();
        }
        if (normalizedKeyword.length() > 100) {
            normalizedKeyword = normalizedKeyword.substring(0, 100);
        }

        List<Service> directMatches = serviceDAO.searchByKeyword(normalizedKeyword);
        if (!directMatches.isEmpty()) {
            return directMatches;
        }

        String foldedKeyword = foldText(normalizedKeyword);
        List<String> tokens = java.util.Arrays.stream(foldedKeyword.split("\\s+"))
                .map(String::trim)
                .filter(token -> !token.isEmpty())
                .toList();

        return serviceDAO.findAll().stream()
                .map(service -> new ServiceMatch(service, score(service, foldedKeyword, tokens)))
                .filter(match -> match.score > 0)
                .sorted((left, right) -> Integer.compare(right.score, left.score))
                .map(match -> match.service)
                .filter(Objects::nonNull)
                .limit(10)
                .toList();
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
        return serviceDAO.delete(id);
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

    private int score(Service service, String foldedKeyword, List<String> tokens) {
        if (service == null || service.getServiceName() == null || service.getServiceName().isBlank()) {
            return 0;
        }

        String foldedServiceName = foldText(service.getServiceName());
        int score = 0;

        if (foldedServiceName.contains(foldedKeyword)) {
            score += 100;
        }

        for (String token : tokens) {
            if (token.length() < 2) {
                continue;
            }
            if (foldedServiceName.contains(token)) {
                score += 10;
            }
        }

        return score;
    }

    private String foldText(String value) {
        String normalized = Normalizer.normalize(value == null ? "" : value, Normalizer.Form.NFD);
        return normalized
                .replaceAll("\\p{M}+", "")
                .replace('đ', 'd')
                .replace('Đ', 'D')
                .toLowerCase(Locale.ROOT)
                .trim();
    }

    private static class ServiceMatch {
        private final Service service;
        private final int score;

        private ServiceMatch(Service service, int score) {
            this.service = service;
            this.score = score;
        }
    }
}
