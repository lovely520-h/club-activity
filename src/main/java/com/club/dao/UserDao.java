package com.club.dao;

import com.club.entity.User;
import com.club.util.DBUtil;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/** 用户数据访问层 */
public class UserDao {

    private final QueryRunner qr = DBUtil.getRunner();

    private static final String COLS =
        "id, username, password, real_name AS realName, role, student_no AS studentNo, " +
        "phone, club_id AS clubId, status, create_time AS createTime";

    /** 登录校验 */
    public User login(String username, String password) throws SQLException {
        String sql = "SELECT " + COLS + " FROM sys_user WHERE username=? AND password=? AND status=1";
        return qr.query(sql, new BeanHandler<>(User.class), username, password);
    }

    /** 按账号查询（含禁用） */
    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT " + COLS + " FROM sys_user WHERE username=?";
        return qr.query(sql, new BeanHandler<>(User.class), username);
    }

    public User findById(int id) throws SQLException {
        String sql = "SELECT " + COLS + " FROM sys_user WHERE id=?";
        return qr.query(sql, new BeanHandler<>(User.class), id);
    }

    /** 全部用户（带社团名） */
    public List<User> listAll() throws SQLException {
        String sql = "SELECT u.id, u.username, u.real_name AS realName, u.role, " +
                "u.student_no AS studentNo, u.phone, u.club_id AS clubId, u.status, " +
                "u.create_time AS createTime, c.name AS clubName " +
                "FROM sys_user u LEFT JOIN club c ON u.club_id=c.id ORDER BY u.id";
        return qr.query(sql, new BeanListHandler<>(User.class));
    }

    /** 新增用户（管理员创建社团账号，支持事务传入连接） */
    public int insert(Connection conn, User u) throws SQLException {
        String sql = "INSERT INTO sys_user(username,password,real_name,role,student_no,phone,club_id,status) " +
                "VALUES(?,?,?,?,?,?,?,1)";
        return qr.update(conn, sql,
                u.getUsername(), u.getPassword(), u.getRealName(), u.getRole(),
                u.getStudentNo(), u.getPhone(), u.getClubId());
    }

    /** 学生自助注册 */
    public int insertStudent(String username, String password, String realName, String studentNo, String phone) throws SQLException {
        String sql = "INSERT INTO sys_user(username,password,real_name,role,student_no,phone,status) VALUES(?,?,?,'STUDENT',?,?,1)";
        return qr.update(sql, username, password, realName, studentNo, phone);
    }

    public int updateStatus(int id, int status) throws SQLException {
        return qr.update("UPDATE sys_user SET status=? WHERE id=?", status, id);
    }

    public int updateUser(User u) throws SQLException {
        String sql = "UPDATE sys_user SET real_name=?, phone=?, student_no=?, club_id=? WHERE id=?";
        return qr.update(sql, u.getRealName(), u.getPhone(), u.getStudentNo(), u.getClubId(), u.getId());
    }

    public int delete(int id) throws SQLException {
        return qr.update("DELETE FROM sys_user WHERE id=?", id);
    }

    public long countByRole(String role) throws SQLException {
        Long n = qr.query("SELECT COUNT(*) FROM sys_user WHERE role=?", new ScalarHandler<Long>(), role);
        return n == null ? 0 : n;
    }

    public long countAll() throws SQLException {
        Long n = qr.query("SELECT COUNT(*) FROM sys_user", new ScalarHandler<Long>());
        return n == null ? 0 : n;
    }
}
