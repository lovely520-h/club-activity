package com.club.dao;

import com.club.entity.Registration;
import com.club.util.DBUtil;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/** 报名/签到数据访问层 */
public class RegistrationDao {

    private final QueryRunner qr = DBUtil.getRunner();

    private static final String SELECT =
        "SELECT r.id, r.activity_id AS activityId, r.user_id AS userId, r.register_time AS registerTime, " +
        "r.sign_status AS signStatus, r.checkin_type AS checkinType, r.checkin_time AS checkinTime, " +
        "u.real_name AS realName, u.student_no AS studentNo, u.phone, u.username, a.title ";

    /** 查询某活动签到名单 */
    public List<Registration> listByActivity(int activityId) throws SQLException {
        String sql = SELECT + "FROM registration r JOIN sys_user u ON r.user_id=u.id " +
                "JOIN activity a ON r.activity_id=a.id WHERE r.activity_id=? ORDER BY r.id";
        return qr.query(sql, new BeanListHandler<>(Registration.class), activityId);
    }

    /** 查询学生报名的全部活动 */
    public List<Registration> listByUser(int userId) throws SQLException {
        String sql = SELECT + "FROM registration r JOIN sys_user u ON r.user_id=u.id " +
                "JOIN activity a ON r.activity_id=a.id WHERE r.user_id=? ORDER BY r.id DESC";
        return qr.query(sql, new BeanListHandler<>(Registration.class), userId);
    }

    /** 单条报名记录（事务内） */
    public Registration find(Connection conn, int activityId, int userId) throws SQLException {
        String sql = "SELECT id, activity_id AS activityId, user_id AS userId, sign_status AS signStatus " +
                "FROM registration WHERE activity_id=? AND user_id=?";
        return qr.query(conn, sql, new BeanHandler<>(Registration.class), activityId, userId);
    }

    /** 是否已报名 */
    public boolean exists(int activityId, int userId) throws SQLException {
        Long n = qr.query("SELECT COUNT(*) FROM registration WHERE activity_id=? AND user_id=?",
                new ScalarHandler<Long>(), activityId, userId);
        return n != null && n > 0;
    }

    /** 报名人数（事务内，行锁活动后统计） */
    public int countByActivity(Connection conn, int activityId) throws SQLException {
        Long n = qr.query(conn, "SELECT COUNT(*) FROM registration WHERE activity_id=?",
                new ScalarHandler<Long>(), activityId);
        return n == null ? 0 : n.intValue();
    }

    /** 新增报名（事务内） */
    public int insert(Connection conn, int activityId, int userId) throws SQLException {
        return qr.update(conn,
                "INSERT INTO registration(activity_id,user_id,sign_status) VALUES(?,?,'REGISTERED')",
                activityId, userId);
    }

    /** 签到（按学生+活动，校验签到码后调用） */
    public int checkin(int activityId, int userId, String type) throws SQLException {
        return qr.update("UPDATE registration SET sign_status='CHECKED_IN', checkin_type=?, checkin_time=NOW() " +
                "WHERE activity_id=? AND user_id=? AND sign_status='REGISTERED'",
                type, activityId, userId);
    }

    /** 标记缺席 */
    public int markAbsent(int activityId, int userId) throws SQLException {
        return qr.update("UPDATE registration SET sign_status='ABSENT' WHERE activity_id=? AND user_id=?",
                activityId, userId);
    }

    /** 取消报名 */
    public int cancel(int activityId, int userId) throws SQLException {
        return qr.update("DELETE FROM registration WHERE activity_id=? AND user_id=? AND sign_status='REGISTERED'",
                activityId, userId);
    }

    public long countChecked(int activityId) throws SQLException {
        Long n = qr.query("SELECT COUNT(*) FROM registration WHERE activity_id=? AND sign_status='CHECKED_IN'",
                new ScalarHandler<Long>(), activityId);
        return n == null ? 0 : n;
    }
}
