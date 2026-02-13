package org.personal.baseProject.util;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class DateTimeUtil {

    public static final String YMD_FORMATTER_INT_STR = "yyyyMMdd";
    public static final String YMD_HOUR_FORMATTER_INT_STR = "yyyyMMddHH";
    public static final String YMD_HMS_FORMATTER_INT_STR = "yyyyMMddHHmmss";
    public static final String YMD_FORMATTER_STR = "yyyy-MM-dd";
    public static final String YMD_HOUR_FORMATTER_STR = "yyyy-MM-dd HH";
    public static final String YMD_HMS_FORMATTER_STR = "yyyy-MM-dd HH:mm:ss";
    public static final String MONTH_FORMATTER_INT_STR = "yyyyMM";
    public static final String MONTH_FORMATTER_STR = "yyyy-MM";
    public static final String TIME_FORMATTER_STR = "HH:mm:ss";
    public static final String YEAR_FORMATTER_STR = "yyyy";

    public static final String TIMEZONE_US_PACIFIC = "US/Pacific";
    public static final String TIMEZONE_ASIA_SHANGHAI = "Asia/Shanghai";
    public static final String TIMEZONE_UTC = "UTC";

    public static final DateTimeFormatter YMD_FORMATTER_INT = DateTimeFormatter.ofPattern(YMD_FORMATTER_INT_STR);
    public static final DateTimeFormatter YMD_HMS_FORMATTER_INT = DateTimeFormatter.ofPattern(YMD_HMS_FORMATTER_INT_STR);
    public static final DateTimeFormatter YMD_FORMATTER = DateTimeFormatter.ofPattern(YMD_FORMATTER_STR);
    public static final DateTimeFormatter YMD_HMS_FORMATTER = DateTimeFormatter.ofPattern(YMD_HMS_FORMATTER_STR);

    /**
     * 将 Date 格式化为字符串
     */
    public static String formatDate(Date date, String pattern, String zoneIdStr) {
        ZonedDateTime zonedDateTime = convertDateToZonedDateTime(date, zoneIdStr);
        return formatDate(zonedDateTime, pattern);
    }

    /**
     * 将 ZonedDateTime 格式化为字符串
     */
    public static String formatDate(ZonedDateTime zonedDateTime, String pattern) {
        return zonedDateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 将 LocalDateTime 格式化为字符串
     */
    public static String formatLocalDateTime(LocalDateTime localDateTime, String pattern) {
        return localDateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 将 LocalDate 格式化为字符串
     */
    public static String formatLocalDate(LocalDate localDate, String pattern) {
        return localDate.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 将 LocalTime 格式化为字符串
     */
    public static String formatLocalTime(LocalTime localTime, String pattern) {
        return localTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 将字符串解析为 LocalDate
     */
    public static LocalDate parseLocalDate(String dateStr, String pattern) {
        return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 将字符串解析为 LocalDateTime
     */
    public static LocalDateTime parseLocalDateTime(String dateTimeStr, String pattern) {
        return LocalDateTime.parse(dateTimeStr, DateTimeFormatter.ofPattern(pattern));
    }

    /**
     * 将字符串解析为 ZonedDateTime
     */
    public static ZonedDateTime parseZonedDateTime(String dateTimeStr, String pattern, String zoneIdStr) {
        LocalDateTime localDateTime = parseLocalDateTime(dateTimeStr, pattern);
        return localDateTime.atZone(ZoneId.of(zoneIdStr));
    }

    /**
     * 将字符串解析为 Date
     */
    public static Date parseDate(String dateStr, String pattern, String zoneIdStr) {
        ZonedDateTime zonedDateTime = parseZonedDateTime(dateStr, pattern, zoneIdStr);
        return convertZonedDateTimeToDate(zonedDateTime);
    }

    /**
     * Date 转 ZonedDateTime
     */
    public static ZonedDateTime convertDateToZonedDateTime(Date date, String zoneIdStr) {
        return ZonedDateTime.ofInstant(date.toInstant(), ZoneId.of(zoneIdStr));
    }

    /**
     * ZonedDateTime 转 Date
     */
    public static Date convertZonedDateTimeToDate(ZonedDateTime zonedDateTime) {
        return Date.from(zonedDateTime.toInstant());
    }

    /**
     * Date 转 LocalDateTime
     */
    public static LocalDateTime convertDateToLocalDateTime(Date date, String zoneIdStr) {
        return date.toInstant().atZone(ZoneId.of(zoneIdStr)).toLocalDateTime();
    }

    /**
     * LocalDateTime 转 Date
     */
    public static Date convertLocalDateTimeToDate(LocalDateTime localDateTime, String zoneIdStr) {
        return Date.from(localDateTime.atZone(ZoneId.of(zoneIdStr)).toInstant());
    }

    /**
     * Date 转 LocalDate
     */
    public static LocalDate convertDateToLocalDate(Date date, String zoneIdStr) {
        return date.toInstant().atZone(ZoneId.of(zoneIdStr)).toLocalDate();
    }

    /**
     * LocalDate 转 Date (当天开始时间)
     */
    public static Date convertLocalDateToDate(LocalDate localDate, String zoneIdStr) {
        return Date.from(localDate.atStartOfDay(ZoneId.of(zoneIdStr)).toInstant());
    }

    /**
     * LocalDateTime 转 ZonedDateTime
     */
    public static ZonedDateTime convertLocalDateTimeToZonedDateTime(LocalDateTime localDateTime, String zoneIdStr) {
        return localDateTime.atZone(ZoneId.of(zoneIdStr));
    }

    /**
     * ZonedDateTime 转 LocalDateTime
     */
    public static LocalDateTime convertZonedDateTimeToLocalDateTime(ZonedDateTime zonedDateTime) {
        return zonedDateTime.toLocalDateTime();
    }

    /**
     * 时区转换
     */
    public static ZonedDateTime convertTimeZone(ZonedDateTime zonedDateTime, String targetZoneIdStr) {
        return zonedDateTime.withZoneSameInstant(ZoneId.of(targetZoneIdStr));
    }

    /**
     * 时间戳(毫秒)转 LocalDateTime
     */
    public static LocalDateTime timestampToLocalDateTime(long timestamp, String zoneIdStr) {
        return Instant.ofEpochMilli(timestamp).atZone(ZoneId.of(zoneIdStr)).toLocalDateTime();
    }

    /**
     * 时间戳(秒)转 LocalDateTime
     */
    public static LocalDateTime timestampSecondsToLocalDateTime(long timestampSeconds, String zoneIdStr) {
        return Instant.ofEpochSecond(timestampSeconds).atZone(ZoneId.of(zoneIdStr)).toLocalDateTime();
    }

    /**
     * LocalDateTime 转时间戳(毫秒)
     */
    public static long localDateTimeToTimestamp(LocalDateTime localDateTime, String zoneIdStr) {
        return localDateTime.atZone(ZoneId.of(zoneIdStr)).toInstant().toEpochMilli();
    }

    /**
     * LocalDateTime 转时间戳(秒)
     */
    public static long localDateTimeToTimestampSeconds(LocalDateTime localDateTime, String zoneIdStr) {
        return localDateTime.atZone(ZoneId.of(zoneIdStr)).toEpochSecond();
    }

    /**
     * Date 转时间戳(毫秒)
     */
    public static long dateToTimestamp(Date date) {
        return date.getTime();
    }

    /**
     * 时间戳(毫秒)转 Date
     */
    public static Date timestampToDate(long timestamp) {
        return new Date(timestamp);
    }

    /**
     * 计算两个日期之间的天数差
     */
    public static long daysBetween(LocalDate start, LocalDate end) {
        return ChronoUnit.DAYS.between(start, end);
    }

    /**
     * 计算两个日期之间的月数差
     */
    public static long monthsBetween(LocalDate start, LocalDate end) {
        return ChronoUnit.MONTHS.between(start, end);
    }

    /**
     * 计算两个日期之间的年数差
     */
    public static long yearsBetween(LocalDate start, LocalDate end) {
        return ChronoUnit.YEARS.between(start, end);
    }

}
