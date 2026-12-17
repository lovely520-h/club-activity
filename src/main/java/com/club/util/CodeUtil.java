package com.club.util;

import java.security.SecureRandom;

/** 签到码生成工具 */
public final class CodeUtil {
    private static final String CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    private CodeUtil() {}

    /** 生成 6 位签到码（去除易混淆字符） */
    public static String genCheckinCode() {
        StringBuilder sb = new StringBuilder(6);
        for (int i = 0; i < 6; i++) {
            sb.append(CHARS.charAt(RANDOM.nextInt(CHARS.length())));
        }
        return sb.toString();
    }
}
