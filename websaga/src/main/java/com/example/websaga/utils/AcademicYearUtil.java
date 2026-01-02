package com.example.websaga.utils;
import java.time.LocalDate;

public class AcademicYearUtil {

    public static String getCurrentAcademicYear() {
        int year = LocalDate.now().getYear();
        int month = LocalDate.now().getMonthValue();

        // June to May
        if (month >= 6) {
            return year + "-" + (year + 1);
        } else {
            return (year - 1) + "-" + year;
        }
    }
}
