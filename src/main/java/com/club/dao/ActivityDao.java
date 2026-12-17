package com.club.dao;

import com.club.entity.Activity;
import com.club.util.DBUtil;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/** 活动数据访问层 */
public class ActivityDao {

    private final QueryRunner qr = DBUtil.getRunner();

    private static final String SELECT =
        "SELECT a.id, a.club_id AS clubId, a.publisher_id AS publisherId, a.title, a.description, " +
        "a.location, a.start_time AS startTime, a.end_time AS endTime, a.capacity, " +
        "a.reg_deadline AS regDeadline, a.checkin_code AS checkinCode, a.reg_status AS regStatus, " +
        "a.status, a.create_time AS createTime, c.name AS clubName, u.real_name AS publisherName, " +
        "(SELECT COUNT(*) FROM registration r WHERE r.activity_id=a.id) AS signupCount, " +
        "(SELECT COUNT(*) FROM registration r WHERE r.activity_id=a.id AND r.sign_status='CHECKED_IN') AS checkedCount ";

    /** 学生可见活动（未归档），带当前用户报名状态 */
    public List<Activity> listVisible(int userId) throws SQLException {
        String sql = SELECT +
                ", (SELECT r.sign_status FROM registration r WHERE r.activity_id=a.id AND r.user_id=?) AS applyStatus " +
                "FROM activity a JOIN club c ON a.club_id=c.id JOIN sys_user u ON a.publisher_id=u.id " +
                "WHERE a.status IN ('PUBLISHED','ONGOING','ENDED') ORDER BY a.start_time DESC";
        return qr.query(sql, new BeanListHandler<>(Activity.class), userId);
    }

    /** 负责人发布的全部活动 */
    public List<Activity> listByPublisher(int publisherId) throws SQLException {
        String sql = SELECT + "FROM activity a JOIN club c ON a.club_id=c.id " +
                "JOIN sys_user u ON a.publisher_id=u.id WHERE a.publisher_id=? ORDER BY a.id DESC";
        return qr.query(sql, new BeanListHandler<>(Activity.class), publisherId);
    }

    /** 全部活动（管理员统计） */
    public List<Activity> listAll() throws SQLException {
        String sql = SELECT + "FROM activity a JOIN club c ON a.club_id=c.id " +
                "JOIN sys_user u ON a.publisher_id=u.id ORDER BY a.id DESC";
        return qr.query(sql, new BeanListHandler<>(Activity.class));
    }

    public Activity findById(int id) throws SQLException {
        String sql = SELECT + "FROM activity a JOIN club c ON a.club_id=c.id " +
                "JOIN sys_user u ON a.publisher_id=u.id WHERE a.id=?";
        return qr.query(sql, new BeanHandler<>(Activity.class), id);
    }

    /** 处于签到中的活动（供学生表单签到选择） */
    public List<Activity> listOngoing() throws SQLException {
        String sql = SELECT + "FROM activity a JOIN club c ON a.club_id=c.id " +
                "JOIN sys_user u ON a.publisher_id=u.id WHERE a.status='ONGOING' ORDER BY a.id DESC";
        return qr.query(sql, new BeanListHandler<>(Activity.class));
    }

    /** 查询当前用户对某活动的报名状态 */
    public String findApplyStatus(int activityId, int userId) throws SQLException {
        String sql = "SELECT sign_status FROM registration WHERE activity_id=? AND user_id=?";
        String s = qr.query(sql, new org.apache.commons.dbutils.handlers.ScalarHandler<String>(), activityId, userId);
        return s;
    }

    /** 支持事务的行锁查询（报名并发控制） */
    public Activity findForUpdate(Connection conn, int id) throws SQLException {
        String sql = "SELECT id, capacity, reg_status AS regStatus, reg_deadline AS regDeadline, " +
                "status, title FROM activity WHERE id=? FOR UPDATE";
        return qr.query(conn, sql, new BeanHandler<>(Activity.class), id);
    }

    public int insert(Activity a) throws SQLException {
        String sql = "INSERT INTO activity(club_id,publisher_id,title,description,location,start_time,end_time," +
                "capacity,reg_deadline,checkin_code,reg_status,status) VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
        return qr.update(sql,
                a.getClubId(), a.getPublisherId(), a.getTitle(), a.getDescription(), a.getLocation(),
                a.getStartTime(), a.getEndTime(), a.getCapacity(), a.getRegDeadline(),
                a.getCheckinCode(), a.getRegStatus(), a.getStatus());
    }

    public int update(Activity a) throws SQLException {
        String sql = "UPDATE activity SET title=?,description=?,location=?,start_time=?,end_time=?," +
                "capacity=?,reg_deadline=? WHERE id=?";
        return qr.update(sql,
                a.getTitle(), a.getDescription(), a.getLocation(), a.getStartTime(), a.getEndTime(),
                a.getCapacity(), a.getRegDeadline(), a.getId());
    }

    public int updateStatus(int id, String status) throws SQLException {
        return qr.update("UPDATE activity SET status=? WHERE id=?", status, id);
    }

    public int updateRegStatus(Connection conn, int id, String regStatus) throws SQLException {
        return qr.update(conn, "UPDATE activity SET reg_status=? WHERE id=?", regStatus, id);
    }

    public int regenCheckinCode(int id, String code) throws SQLException {
        return qr.update("UPDATE activity SET checkin_code=? WHERE id=?", code, id);
    }

    /** 按签到码查找进行中的活动 */
    public Activity findByCheckinCode(String code) throws SQLException {
        String sql = "SELECT id, title, status, checkin_code AS checkinCode FROM activity " +
                "WHERE checkin_code=? AND status='ONGOING'";
        return qr.query(sql, new BeanHandler<>(Activity.class), code);
    }

    public long countAll() throws SQLException {
        Long n = qr.query("SELECT COUNT(*) FROM activity", new ScalarHandler<Long>());
        return n == null ? 0 : n;
    }
}
