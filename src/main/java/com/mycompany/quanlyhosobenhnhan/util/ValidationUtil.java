package com.mycompany.quanlyhosobenhnhan.util;

public final class ValidationUtil {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private static final String PHONE_REGEX = "^0\\d{9}$";

    private ValidationUtil() {
    }

    public static String requireTrimmed(String value, String message) throws ValidationException {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException(message);
        }
        return value.trim();
    }

    public static String requireMinLength(String value, int minLength, String message) throws ValidationException {
        String trimmed = requireTrimmed(value, message);
        if (trimmed.length() < minLength) {
            throw new ValidationException(message);
        }
        return trimmed;
    }

    public static String normalizeUppercase(String value, String requiredMessage) throws ValidationException {
        return requireTrimmed(value, requiredMessage).toUpperCase();
    }

    public static String validateEmail(String email) throws ValidationException {
        String trimmed = requireTrimmed(email, "Email không được để trống");
        if (!trimmed.matches(EMAIL_REGEX)) {
            throw new ValidationException("Email không hợp lệ");
        }
        return trimmed;
    }

    public static String validatePhone(String phone) throws ValidationException {
        String trimmed = requireTrimmed(phone, "Điện thoại không được để trống");
        if (!trimmed.matches(PHONE_REGEX)) {
            throw new ValidationException("Điện thoại phải bắt đầu bằng 0 + đúng 9 số (0xxxxxxxxx)");
        }
        return trimmed;
    }
}
