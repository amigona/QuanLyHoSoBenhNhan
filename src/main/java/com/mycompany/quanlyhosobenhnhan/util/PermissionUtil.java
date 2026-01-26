package com.mycompany.quanlyhosobenhnhan.util;

public class PermissionUtil {

    // ===== SYSTEM =====
    public static final String ADMIN_ALL = "ADMIN_ALL";

    // ===== USER =====
    public static final String USER_MANAGE = "USER_MANAGE";

    // ===== PATIENT =====
    public static final String PATIENT_CREATE = "PATIENT_CREATE";
    public static final String PATIENT_VIEW = "PATIENT_VIEW";
    public static final String PATIENT_UPDATE = "PATIENT_UPDATE";

    // ===== MEDICAL =====
    public static final String MEDICAL_RECORD_CREATE = "MEDICAL_RECORD_CREATE";
    public static final String MEDICAL_RECORD_VIEW = "MEDICAL_RECORD_VIEW";

    // ===== PHARMACY =====
    public static final String MEDICINE_MANAGE = "MEDICINE_MANAGE";

    // ===== BILLING =====
    public static final String INVOICE_VIEW = "INVOICE_VIEW";

    private PermissionUtil() {
    }
}
