package com.jasamedika_test.hrapp.util;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public final class DateUtils {

    private DateUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Convert date string (format: yyyy-MM-dd) to epoch milliseconds
     * 
     * @param dateString date in format "yyyy-MM-dd" (e.g., "1996-10-24")
     * @return epoch milliseconds or null if input is null/empty
     */
    public static Long toEpoch(String dateString) {
        if (dateString == null || dateString.isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateString)
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli();
    }

    /**
     * Convert LocalDate to epoch milliseconds
     * 
     * @param date LocalDate object
     * @return epoch milliseconds or null if input is null
     */
    public static Long toEpoch(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.atStartOfDay(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli();
    }

    /**
     * Convert LocalDateTime to epoch milliseconds
     * 
     * @param dateTime LocalDateTime object
     * @return epoch milliseconds or null if input is null
     */
    public static Long toEpoch(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.atZone(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli();
    }

    /**
     * Convert epoch milliseconds to LocalDate
     * 
     * @param epochMilli epoch milliseconds
     * @return LocalDate or null if input is null
     */
    public static LocalDate toLocalDate(Long epochMilli) {
        if (epochMilli == null) {
            return null;
        }
        return Instant.ofEpochMilli(epochMilli)
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }

    /**
     * Convert epoch milliseconds to LocalDateTime
     * 
     * @param epochMilli epoch milliseconds
     * @return LocalDateTime or null if input is null
     */
    public static LocalDateTime toLocalDateTime(Long epochMilli) {
        if (epochMilli == null) {
            return null;
        }
        return Instant.ofEpochMilli(epochMilli)
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }

    /**
     * Convert epoch milliseconds to formatted date string
     * 
     * @param epochMilli epoch milliseconds
     * @param pattern    date format pattern (e.g., "yyyy-MM-dd", "dd/MM/yyyy")
     * @return formatted date string or null if input is null
     */
    public static String formatDate(Long epochMilli, String pattern) {
        if (epochMilli == null) {
            return null;
        }
        LocalDate date = toLocalDate(epochMilli);
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * Get current time as epoch milliseconds
     * 
     * @return current epoch milliseconds
     */
    public static Long now() {
        return System.currentTimeMillis();
    }
}
