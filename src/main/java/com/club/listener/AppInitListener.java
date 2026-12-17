package com.club.listener;

import com.club.util.DBUtil;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 应用启动监听器（ServletContextListener）
 * 1) 应用启动时检测数据库连接池
 * 2) 初始化在线人数计数器并放入 ServletContext
 * 3) 应用关闭时释放连接池资源
 */
@WebListener
public class AppInitListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        boolean ok = DBUtil.testConnection();
        sce.getServletContext().setAttribute("dbOk", ok);
        sce.getServletContext().setAttribute("onlineCount", new AtomicInteger(0));
        sce.getServletContext().setAttribute("appStartTime", new java.util.Date());
        if (ok) {
            System.out.println("[AppInitListener] 应用启动成功，数据库连接正常");
        } else {
            System.err.println("[AppInitListener] 警告：数据库连接失败，请检查 db.properties");
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        DBUtil.closeDataSource();
        System.out.println("[AppInitListener] 应用关闭，资源已释放");
    }
}
