package com.club.dao;

import com.club.entity.Club;
import com.club.util.DBUtil;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/** 社团数据访问层 */
public class ClubDao {

    private final QueryRunner qr = DBUtil.getRunner();

    private static final String COLS =
        "id, name, description, leader_user_id AS leaderUserId, publish_approved AS publishApproved, " +
        "status, create_time AS createTime";

    public List<Club> listAll() throws SQLException {
        String sql = "SELECT c.id, c.name, c.description, c.leader_user_id AS leaderUserId, " +
                "c.publish_approved AS publishApproved, c.status, c.create_time AS createTime, " +
                "u.real_name AS leaderName, " +
                "(SELECT COUNT(*) FROM sys_user su WHERE su.club_id=c.id) AS memberCount " +
                "FROM club c LEFT JOIN sys_user u ON c.leader_user_id=u.id ORDER BY c.id";
        return qr.query(sql, new BeanListHandler<>(Club.class));
    }

    public Club findById(int id) throws SQLException {
        String sql = "SELECT " + COLS + " FROM club WHERE id=?";
        return qr.query(sql, new BeanHandler<>(Club.class), id);
    }

    public int insert(Connection conn, Club club) throws SQLException {
        String sql = "INSERT INTO club(name,description,leader_user_id,publish_approved,status) VALUES(?,?,?,?,1)";
        return qr.update(conn, sql,
                club.getName(), club.getDescription(), club.getLeaderUserId(), club.getPublishApproved());
    }

    public int insertStandalone(Club club) throws SQLException {
        String sql = "INSERT INTO club(name,description,leader_user_id,publish_approved,status) VALUES(?,?,?,?,1)";
        return qr.update(sql, club.getName(), club.getDescription(),
                club.getLeaderUserId(), club.getPublishApproved());
    }

    /** 事务内回写社团负责人ID */
    public int updateLeader(Connection conn, int clubId, int leaderId) throws SQLException {
        return qr.update(conn, "UPDATE club SET leader_user_id=? WHERE id=?", leaderId, clubId);
    }

    public int updateApprove(int id, int approved) throws SQLException {
        return qr.update("UPDATE club SET publish_approved=? WHERE id=?", approved, id);
    }

    public int updateStatus(int id, int status) throws SQLException {
        return qr.update("UPDATE club SET status=? WHERE id=?", status, id);
    }

    public int updateClub(Club club) throws SQLException {
        String sql = "UPDATE club SET name=?, description=?, leader_user_id=? WHERE id=?";
        return qr.update(sql, club.getName(), club.getDescription(), club.getLeaderUserId(), club.getId());
    }

    public long countAll() throws SQLException {
        Long n = qr.query("SELECT COUNT(*) FROM club", new ScalarHandler<Long>());
        return n == null ? 0 : n;
    }

    public long countPending() throws SQLException {
        Long n = qr.query("SELECT COUNT(*) FROM club WHERE publish_approved=0 AND status=1", new ScalarHandler<Long>());
        return n == null ? 0 : n;
    }
}
