package com.mycompany.quanlyhosobenhnhan.util;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.mycompany.quanlyhosobenhnhan.DAO.auth.PermissionDAO;
import com.mycompany.quanlyhosobenhnhan.DAO.auth.RolePermissionDAO;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.Permission;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.RolePermission;
import com.mycompany.quanlyhosobenhnhan.Entity.auth.User;

public class SessionContext {

    private static User currentUser;
    private static final List<Permission> permissions = new ArrayList<>();

    private static final PermissionDAO permissionDAO = new PermissionDAO();
    private static final RolePermissionDAO rolePermissionDAO = new RolePermissionDAO();

    private SessionContext() {
    }

    public static void setUser(User user) {
        currentUser = user;
        if (user != null) {
            loadPermissions(user.getRoleId());
        }
    }

    private static void loadPermissions(int roleId) {
        permissions.clear();

        List<RolePermission> rolePermissions = rolePermissionDAO.findByRoleId(roleId);

        for (RolePermission rp : rolePermissions) {
            Permission permission = permissionDAO.findById(rp.getPermissionId());
            if (permission != null) {
                // Fallback cho DB cũ chưa set component_class nhưng role vẫn cần hiện menu.
                if ((permission.getComponentClass() == null || permission.getComponentClass().isBlank())
                        && "APPOINTMENT_MANAGE".equals(permission.getCode())) {
                    permission.setComponentClass("AppointmentGUI");
                }
                if ("PRESCRIPTION_MANAGE".equals(permission.getCode())
                        && (permission.getComponentClass() == null
                                || permission.getComponentClass().isBlank()
                                || "PresciptionUI".equals(permission.getComponentClass()))) {
                    permission.setComponentClass("PrescriptionGUI");
                }
                if ("INVOICE_MANAGE".equals(permission.getCode())
                        && (permission.getComponentClass() == null
                                || permission.getComponentClass().isBlank()
                                || "InvoiceUI".equals(permission.getComponentClass()))) {
                    permission.setName("Hóa đơn");
                    permission.setComponentClass("InvoiceGUI");
                }
                if (currentUser != null
                        && currentUser.getRoleId() == 2
                        && "MEDICAL_RECORD_MANAGE".equals(permission.getCode())) {
                    permission.setName("Khám bệnh");
                    permission.setComponentClass("DoctorAppointmentModulePanel");
                }
                // Admin fallback for DoctorScheduleGUI
                if (currentUser != null
                        && currentUser.getRoleId() == 1
                        && "DOCTORSCHEDULE_MANAGE".equals(permission.getCode())) {
                    permission.setName("Lịch khám tuần");
                    permission.setComponentClass("DoctorScheduleGUI");
                }
                permissions.add(permission);
            }
        }
    }

    public static User getUser() {
        return currentUser;
    }

    /**
     * Get list of full Permission objects
     */
    public static List<Permission> getPermissions() {
        return new ArrayList<>(permissions);
    }

    /**
     * Legacy: get permission codes
     */
    public static List<String> getPermissionCodes() {
        return permissions.stream()
                .map(Permission::getCode)
                .collect(Collectors.toList());
    }

    /**
     * Check if user has specific permission code
     */
    public static boolean hasPermission(String permissionCode) {
        return permissions.stream()
                .anyMatch(p -> p.getCode().equals(permissionCode));
    }

    public static void clear() {
        currentUser = null;
        permissions.clear();
    }
}
