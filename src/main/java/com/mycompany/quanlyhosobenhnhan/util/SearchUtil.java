package com.mycompany.quanlyhosobenhnhan.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.mycompany.quanlyhosobenhnhan.BUS.pharmacy.PrescriptionBUS.PrescriptionDisplayData;
import com.mycompany.quanlyhosobenhnhan.enums.PrescriptionStatus;

public final class SearchUtil {

    private SearchUtil() {
    }

    public static String normalizeKeyword(String keyword) {
        return keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);
    }

    public static boolean contains(String source, String keyword) {
        return source != null && source.toLowerCase(Locale.ROOT).contains(normalizeKeyword(keyword));
    }

    public static <E extends Enum<E>> E getEnumSelection(Object selectedItem, Class<E> enumType) {
        return enumType.isInstance(selectedItem) ? enumType.cast(selectedItem) : null;
    }

    public static List<PrescriptionDisplayData> filterPrescriptionTable(
            List<PrescriptionDisplayData> source,
            String keyword,
            PrescriptionStatus status) {

        String normalizedKeyword = normalizeKeyword(keyword);
        List<PrescriptionDisplayData> result = new ArrayList<>();

        for (PrescriptionDisplayData data : source) {
            if (status != null && data.getStatus() != status) {
                continue;
            }

            if (normalizedKeyword.isEmpty()
                    || contains(data.getPatientName(), normalizedKeyword)
                    || contains(data.getDoctorName(), normalizedKeyword)
                    || contains(data.getPrescriptionIdText(), normalizedKeyword)
                    || contains(data.getMedicalRecordIdText(), normalizedKeyword)) {
                result.add(data);
            }
        }

        return result;
    }
}
