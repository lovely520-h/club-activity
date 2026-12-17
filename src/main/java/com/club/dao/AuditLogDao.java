package com.club.dao;

import com.club.entity.AuditLog;
import com.club.util.DBUtil;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/** 操作日志数据访问层 */
public class AuditLogDao {

    private final QueryRunner qr = DBUtil.getRunner();

    /** 写入日志（可传入已有连接参与事务） */
    public void log(Connection conn, Integer operatorId, String operator, String action) throws SQLException {
        qr.update(conn, "INSERT INTO audit_log(operator_id,operator,action) VALUES(?,?,?)",
                operatorId, operator, action);
    }

    public void log(Integer operatorId, String operator, String action) {
        try {
            qr.update("INSERT INTO audit_log(operator_id,operator,action) VALUES(?,?,?)",
                    operatorId, operator, action);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<AuditLog> listAll() throws SQLException {
        String sql = "SELECT id, operator_id AS operatorId, operator, action, " +
                "create_time AS createTime FROM audit_log ORDER BY id DESC LIMIT 100";
        return qr.query(sql, new BeanListHandler<>(AuditLog.class));
    }
}
