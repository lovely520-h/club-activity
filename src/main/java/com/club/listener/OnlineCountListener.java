package com.club.listener;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 在线人数监听器（HttpSessionListener）
 * 会话创建 +1，销毁 -1，实时统计当前在线会话数
 */
@WebListener
public class OnlineCountListener implements HttpSessionListener {

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        increment(se.getSession().getServletContext(), 1);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        increment(se.getSession().getServletContext(), -1);
    }

    @SuppressWarnings("unchecked")
    private void increment(ServletContext ctx, int delta) {
        Object obj = ctx.getAttribute("onlineCount");
        if (obj instanceof AtomicInteger) {
            AtomicInteger counter = (AtomicInteger) obj;
            int value = delta > 0 ? counter.incrementAndGet() : counter.decrementAndGet();
            ctx.setAttribute("onlineCountValue", Math.max(value, 0));
        }
    }
}
