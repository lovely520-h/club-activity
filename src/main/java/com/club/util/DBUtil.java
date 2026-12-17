package com.club.util;

import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.commons.dbutils.QueryRunner;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

/**
 * 数据库工具类
 * 基于 DBCP 连接池 + Commons DbUtils QueryRunner
 * QueryRunner 绑定 DataSource，非事务操作自动获取并归还连接；事务操作由调用方传入 Connection
 */
public final class DBUtil {

    private static BasicDataSource dataSource;
    private static QueryRunner runner;

    static {
        try {
            Properties props = new Properties();
            InputStream in = DBUtil.class.getClassLoader().getResourceAsStream("db.properties");
            if (in == null) {
                throw new RuntimeException("无法加载 db.properties 配置文件");
            }
            props.load(in);
            in.close();

            BasicDataSource ds = new BasicDataSource();
            ds.setDriverClassName(props.getProperty("jdbc.driver"));
            ds.setUrl(props.getProperty("jdbc.url"));
            ds.setUsername(props.getProperty("jdbc.username"));
            ds.setPassword(props.getProperty("jdbc.password"));
            ds.setInitialSize(Integer.parseInt(props.getProperty("ds.initialSize", "2")));
            ds.setMaxTotal(Integer.parseInt(props.getProperty("ds.maxTotal", "20")));
            ds.setMaxIdle(Integer.parseInt(props.getProperty("ds.maxIdle", "10")));
            ds.setMinIdle(Integer.parseInt(props.getProperty("ds.minIdle", "2")));
            ds.setMaxWaitMillis(Long.parseLong(props.getProperty("ds.maxWaitMillis", "3000")));
            dataSource = ds;
            runner = new QueryRunner(ds);
            System.out.println("[DBUtil] DBCP 连接池初始化成功");
        } catch (Exception e) {
            throw new RuntimeException("初始化数据库连接池失败", e);
        }
    }

    private DBUtil() {}

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    /** 获取绑定 DataSource 的 QueryRunner（非事务操作直接用，自动归还连接） */
    public static QueryRunner getRunner() {
        return runner;
    }

    public static BasicDataSource getDataSource() {
        return dataSource;
    }

    /** 关闭连接池（应用卸载时由 Listener 调用） */
    public static void closeDataSource() {
        try {
            if (dataSource != null) {
                dataSource.close();
                System.out.println("[DBUtil] 连接池已关闭");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /** 供启动检测使用 */
    public static boolean testConnection() {
        Connection conn = null;
        try {
            conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (conn != null) {
                try { conn.close(); } catch (SQLException ignored) {}
            }
        }
    }
}
