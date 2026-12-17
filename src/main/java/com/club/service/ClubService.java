package com.club.service;

import com.club.dao.ClubDao;
import com.club.dao.UserDao;
import com.club.entity.Club;
import com.club.entity.User;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/** 社团业务层：管理员管理社团账号、审核发布权限 */
public class ClubService {

    private final ClubDao dao = new ClubDao();
    private final UserDao userDao = new UserDao();

    /** 管理员创建社团账号：在一个事务里同时创建负责人账号与社团 */
    public String createClubAccount(String clubName, String desc, String leaderUsername,
                                    String leaderPassword, String leaderRealName) {
        if (clubName == null || clubName.trim().isEmpty()) return "社团名称不能为空";
        if (leaderUsername == null || leaderUsername.trim().isEmpty()) return "负责人账号不能为空";
        Connection conn = null;
        try {
            if (userDao.findByUsername(leaderUsername.trim()) != null) return "负责人账号已存在";
            conn = com.club.util.DBUtil.getConnection();
            conn.setAutoCommit(false);

            // 先建社团（负责人ID暂时为空）
            Club club = new Club();
            club.setName(clubName.trim());
            club.setDescription(desc);
            club.setPublishApproved(0); // 默认未审核，需管理员后续审核发布权限
            dao.insert(conn, club);

            // 查询刚建的社团ID
            Integer clubId = null;
            java.sql.Statement st = conn.createStatement();
            java.sql.ResultSet rs = st.executeQuery("SELECT LAST_INSERT_ID()");
            if (rs.next()) clubId = rs.getInt(1);
            rs.close(); st.close();

            // 创建负责人账号，绑定社团
            User leader = new User();
            leader.setUsername(leaderUsername.trim());
            leader.setPassword(leaderPassword == null || leaderPassword.isEmpty() ? "123456" : leaderPassword);
            leader.setRealName(leaderRealName == null || leaderRealName.isEmpty() ? leaderUsername : leaderRealName);
            leader.setRole("LEADER");
            leader.setClubId(clubId);
            userDao.insert(conn, leader);

            // 回写社团的负责人ID（重新创建 Statement，上一步已关闭）
            Integer leaderId = null;
            java.sql.Statement st2 = conn.createStatement();
            java.sql.ResultSet rs2 = st2.executeQuery("SELECT LAST_INSERT_ID()");
            if (rs2.next()) leaderId = rs2.getInt(1);
            rs2.close(); st2.close();
            dao.updateLeader(conn, clubId, leaderId);

            conn.commit();
            return null;
        } catch (SQLException e) {
            if (conn != null) { try { conn.rollback(); } catch (SQLException ignored) {} }
            e.printStackTrace();
            return "创建失败：" + e.getMessage();
        } finally {
            if (conn != null) {
                try { conn.setAutoCommit(true); conn.close(); } catch (SQLException ignored) {}
            }
        }
    }

    public List<Club> listAll() throws SQLException { return dao.listAll(); }
    public Club findById(int id) throws SQLException { return dao.findById(id); }

    public boolean approve(int id) throws SQLException { return dao.updateApprove(id, 1) > 0; }
    public boolean revoke(int id) throws SQLException { return dao.updateApprove(id, 0) > 0; }
    public boolean toggleStatus(int id) throws SQLException {
        Club c = dao.findById(id);
        if (c == null) return false;
        return dao.updateStatus(id, c.getStatus() == 1 ? 0 : 1) > 0;
    }
    public long countAll() throws SQLException { return dao.countAll(); }
    public long countPending() throws SQLException { return dao.countPending(); }
}
