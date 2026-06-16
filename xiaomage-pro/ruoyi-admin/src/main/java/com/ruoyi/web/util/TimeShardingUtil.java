package com.ruoyi.web.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * 时间分片工具：解析LocalDateTime为yyyyMM，遍历时间区间内的所有月份
 */
public class TimeShardingUtil {
    // 核心格式化规则：年+月（yyyyMM）
    private static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern("yyyyMM");

    /**
     * 格式化时间为yyyyMM（如2025-12-01 → 202512）
     */
    public static String formatMonth(LocalDateTime time) {
        return time.format(MONTH_FORMATTER);
    }

    /**
     * 遍历时间区间内的所有月份（如2025-11-01至2025-12-31 → [202511, 202512]）
     */
    public static List<String> listMonthsInRange(LocalDateTime start, LocalDateTime end) {
        List<String> months = new ArrayList<>();
        LocalDateTime current = start.truncatedTo(ChronoUnit.MONTHS); // 截断到当月第一天
        while (!current.isAfter(end)) {
            months.add(formatMonth(current));
            current = current.plusMonths(1); // 逐月递增
        }
        return months;
    }
}