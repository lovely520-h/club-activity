package com.club.service;

import com.club.dao.ActivityDao;
import com.club.dao.ClubDao;
import com.club.entity.Activity;
import com.club.entity.Club;
import com.club.util.CodeUtil;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

/** 活动业务层 */
public class ActivityService {

    private final ActivityDao dao = new ActivityDao();
    private final ClubDao clubDao = new ClubDao();

    /** 发布活动：校验负责人社团的发布权限 */
    public String publish(Activity a) {
        try {
            Club club = clubDao.findById(a.getClubId());
            if (club == null) return "所属社团不存在";
            if (club.getStatus() == null || club.getStatus() != 1) return "所属社团已停用，无法发布活动";
            if (club.getPublishApproved() == null || club.getPublishApproved() != 1)
                return "本社团尚未通过发布权限审核，请联系管理员";
            if (a.getCapacity() == null || a.getCapacity() <= 0) return "名额上限必须大于0";
            if (a.getStartTime() == null || a.getEndTime() == null || a.getRegDeadline() == null)
                return "请填写完整的时间信息";
            if (a.getEndTime().before(a.getStartTime())) return "结束时间不能早于开始时间";

            a.setCheckinCode(CodeUtil.genCheckinCode());
            a.setRegStatus("OPEN");
            a.setStatus("PUBLISHED");
            dao.insert(a);
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "发布失败：" + e.getMessage();
        }
    }

    public String update(Activity a) throws SQLException {
        if (a.getCapacity() == null || a.getCapacity() <= 0) return "名额上限必须大于0";
        dao.update(a);
        return null;
    }

    /** 开启现场签到：PUBLISHED -> ONGOING，并重置签到码 */
    public String startCheckin(int id) {
        try {
            Activity a = dao.findById(id);
            if (a == null) return "活动不存在";
            if (!"PUBLISHED".equals(a.getStatus())) return "仅报名中的活动可以开启签到";
            dao.updateStatus(id, "ONGOING");
            dao.regenCheckinCode(id, CodeUtil.genCheckinCode());
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "操作失败";
        }
    }

    /** 结束活动（进入待归档） */
    public String endActivity(int id) {
        try {
            dao.updateStatus(id, "ENDED");
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "操作失败";
        }
    }

    /** 归档活动 */
    public String archive(int id) {
        try {
            dao.updateStatus(id, "ARCHIVED");
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "归档失败";
        }
    }

    /** 签到码校验：输入码 -> 进行中的活动 */
    public Activity findByCheckinCode(String code) throws SQLException {
        if (code == null || code.trim().isEmpty()) return null;
        return dao.findByCheckinCode(code.trim().toUpperCase());
    }

    public List<Activity> listVisible(int userId) throws SQLException { return dao.listVisible(userId); }
    public List<Activity> listOngoing() throws SQLException { return dao.listOngoing(); }
    public String findApplyStatus(int activityId, int userId) throws SQLException { return dao.findApplyStatus(activityId, userId); }
    public List<Activity> listByPublisher(int publisherId) throws SQLException { return dao.listByPublisher(publisherId); }
    public List<Activity> listAll() throws SQLException { return dao.listAll(); }
    public long countAll() throws SQLException { return dao.countAll(); }
    public Activity findById(int id) throws SQLException { return dao.findById(id); }

    /** 报名是否已截止 */
    public boolean isDeadlinePassed(Activity a) {
        return a != null && a.getRegDeadline() != null && new Date().after(a.getRegDeadline());
    }
}
