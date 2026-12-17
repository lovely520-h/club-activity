package com.club.util;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;

/** 重定向工具：对查询参数中的中文进行 URL 编码，避免 Tomcat ISO-8859-1 编码异常 */
public final class RedirectUtil {
    private RedirectUtil() {}

    public static void redirect(HttpServletResponse resp, String url, String msg) throws IOException {
        if (msg == null || msg.isEmpty()) {
            resp.sendRedirect(url);
        } else {
            String sep = url.contains("?") ? "&" : "?";
            resp.sendRedirect(url + sep + "msg=" + URLEncoder.encode(msg, "UTF-8"));
        }
    }
}
