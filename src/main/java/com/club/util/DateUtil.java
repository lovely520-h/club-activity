package com.club.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/** 日期格式化与解析工具 */
public final class DateUtil {
    public static final String PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final String PATTERN_MINUTE = "yyyy-MM-dd'T'HH:mm";

    private DateUtil() {}

    public static String format(Date date) {
        if (date == null) return "";
        return new SimpleDateFormat(PATTERN).format(date);
    }

    /** 格式化为 datetime-local 输入框需要的格式 yyyy-MM-ddTHH:mm */
    public static String formatLocal(Date date) {
        if (date == null) return "";
        return new SimpleDateFormat(PATTERN_MINUTE).format(date).replace("'", "");
    }

    /** 解析 datetime-local 表单提交的字符串（含完整校验） */
    public static Date parse(String str) throws ParseException {
        if (str == null || str.trim().isEmpty()) return null;
        str = str.trim();
        // datetime-local 提交格式为 yyyy-MM-ddTHH:mm，优先按此解析
        java.text.ParsePosition pp = new java.text.ParsePosition(0);
        Date d = new SimpleDateFormat(PATTERN_MINUTE).parse(str, pp);
        if (d != null && pp.getIndex() == str.length()) return d;
        // 兼容带秒的格式
        pp = new java.text.ParsePosition(0);
        d = new SimpleDateFormat(PATTERN).parse(str, pp);
        if (d != null && pp.getIndex() == str.length()) return d;
        throw new ParseException("时间格式不正确: " + str, 0);
    }
}
