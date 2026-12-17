package com.club.service;

import com.club.dao.ActivityDao;
import com.club.dao.AuditLogDao;
import com.club.dao.RegistrationDao;
import com.club.entity.Activity;
import com.club.entity.Registration;
import com.club.util.DBUtil;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

/**
 * 报名与签到业务层
 * 核心：报名使用事务 + 行锁，保证「名额上限自动关闭」与「一人不能重复报名」的并发安全
 */
public class RegistrationService {

    private final RegistrationDao dao = new RegistrationDao();
    private final ActivityDao activityDao = new ActivityDao();
    private final AuditLogDao logDao = new AuditLogDao();

    /**
     * 学生报名活动
     * @return null 表示成功，否则返回错误信息
     */
    public String apply(int activityId, int userId, String username) {
        Connection conn = null;
        try {
            conn = DBUtil.getConnection();
            conn.setAutoCommit(false);

            // 行锁锁定活动行，防止并发超卖
            Activity a = activityDao.findForUpdate(conn, activityId);
            if (a == null) { rollback(conn); return "活动不存在"; }
            if (!"PUBLISHED".equals(a.getStatus())) { rollback(conn); return "该活动当前不接受报名"; }
            if (!"OPEN".equals(a.getRegStatus())) { rollback(conn); return "报名已关闭"; }
            if (a.getRegDeadline() != null && new Date().after(a.getRegDeadline())) {
                // 截止时间已过，顺手关闭报名
                activityDao.updateRegStatus(conn, activityId, "CLOSED");
                conn.commit();
                return "报名截止时间已过";
            }

            // 一人不能重复报名
            if (dao.find(conn, activityId, userId) != null) { rollback(conn); return "您已报名该活动，请勿重复报名"; }

            // 名额上限校验
            int count = dao.countByActivity(conn, activityId);
            if (count >= a.getCapacity()) {
                // 达到上限自动关闭报名
                activityDao.updateRegStatus(conn, activityId, "CLOSED");
                conn.commit();
                return "报名人数已达上限，报名已关闭";
            }

            dao.insert(conn, activityId, userId);

            // 报名后再次检查是否刚好达到上限，达到则自动关闭
            int after = dao.countByActivity(conn, activityId);
            if (after >= a.getCapacity()) {
                activityDao.updateRegStatus(conn, activityId, "CLOSED");
            }

            logDao.log(conn, userId, username, "报名活动：" + a.getTitle());
            conn.commit();
            return null;
        } catch (SQLException e) {
            rollback(conn);
            e.printStackTrace();
            return "报名失败：" + e.getMessage();
        } finally {
            if (conn != null) {
                try { conn.setAutoCommit(true); conn.close(); } catch (SQLException ignored) {}
            }
        }
    }

    private void rollback(Connection conn) {
        if (conn != null) { try { conn.rollback(); } catch (SQLException ignored) {} }
    }

    /** 取消报名（仅报名状态可取消，已签到不可取消） */
    public String cancel(int activityId, int userId, String username) {
        try {
            int n = dao.cancel(activityId, userId);
            if (n > 0) {
                // 取消后若名额空出，重新开放报名（截止前）
                Activity a = activityDao.findById(activityId);
                if (a != null && "PUBLISHED".equals(a.getStatus())
                        && (a.getRegDeadline() == null || new Date().after(a.getRegDeadline()) == false)
                        && "CLOSED".equals(a.getRegStatus())) {
                    java.sql.Connection c = DBUtil.getConnection();
                    try {
                        activityDao.updateRegStatus(c, activityId, "OPEN");
                    } finally {
                        try { c.close(); } catch (SQLException ignored) {}
                    }
                }
                logDao.log(userId, username, "取消报名活动ID：" + activityId);
                return null;
            }
            return "无法取消（可能已签到或记录不存在）";
        } catch (SQLException e) {
            e.printStackTrace();
            return "操作失败";
        }
    }

    /** 学生签到：校验签到码 -> 更新签到状态 */
    public String checkinByCode(String code, int userId, String username) {
        try {
            Activity a = activityDao.findByCheckinCode(code);
            if (a == null) return "签到码无效或该活动未开启签到";
            if (!dao.exists(a.getId(), userId)) return "您尚未报名该活动，无法签到";
            int n = dao.checkin(a.getId(), userId, "CODE");
            if (n > 0) {
                logDao.log(userId, username, "签到成功（签到码）：" + a.getTitle());
                return null;
            }
            return "您已签到，无需重复签到";
        } catch (SQLException e) {
            e.printStackTrace();
            return "签到失败";
        }
    }

    /** 表单签到：负责人选择活动与学生进行签到，或学生按活动ID表单签到 */
    public String checkinByForm(int activityId, int userId, String operator, boolean byLeader) {
        try {
            Activity a = activityDao.findById(activityId);
            if (a == null) return "活动不存在";
            if (!"ONGOING".equals(a.getStatus())) return "活动未处于签到中状态";
            if (!dao.exists(activityId, userId)) return "该学生未报名此活动";
            int n = dao.checkin(activityId, userId, "FORM");
            if (n > 0) {
                logDao.log(byLeader ? null : userId, operator, "表单签到：" + a.getTitle());
                return null;
            }
            return "该学生已签到或记录不存在";
        } catch (SQLException e) {
            e.printStackTrace();
            return "签到失败";
        }
    }

    public String markAbsent(int activityId, int userId) {
        try {
            dao.markAbsent(activityId, userId);
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "操作失败";
        }
    }

    public List<Registration> listByActivity(int activityId) throws SQLException { return dao.listByActivity(activityId); }
    public List<Registration> listByUser(int userId) throws SQLException { return dao.listByUser(userId); }
    public boolean hasApplied(int activityId, int userId) throws SQLException { return dao.exists(activityId, userId); }
    public long countChecked(int activityId) throws SQLException { return dao.countChecked(activityId); }
}
