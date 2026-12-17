package com.club.servlet;

import com.club.dao.AuditLogDao;
import com.club.entity.Activity;
import com.club.entity.User;
import com.club.service.ActivityService;
import com.club.service.RegistrationService;
import com.club.util.DateUtil;

import com.club.util.RedirectUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.util.List;

/** 社团负责人活动管理控制器：发布/编辑/开启签到/结束/归档/签到名单/导出 */
@WebServlet("/leader/activity")
public class LeaderActivityServlet extends HttpServlet {
    private final ActivityService service = new ActivityService();
    private final RegistrationService regService = new RegistrationService();
    private final AuditLogDao logDao = new AuditLogDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        String action = req.getParameter("action");
        try {
            if ("list".equals(action)) {
                req.setAttribute("myActivities", service.listByPublisher(user.getId()));
                req.getRequestDispatcher("/WEB-INF/views/activity/manage.jsp").forward(req, resp);
            } else if ("publishPage".equals(action)) {
                req.getRequestDispatcher("/WEB-INF/views/activity/publish.jsp").forward(req, resp);
            } else if ("editPage".equals(action)) {
                Activity a = service.findById(Integer.parseInt(req.getParameter("id")));
                req.setAttribute("activity", a);
                req.setAttribute("startStr", DateUtil.formatLocal(a.getStartTime()));
                req.setAttribute("endStr", DateUtil.formatLocal(a.getEndTime()));
                req.setAttribute("deadlineStr", DateUtil.formatLocal(a.getRegDeadline()));
                req.getRequestDispatcher("/WEB-INF/views/activity/edit.jsp").forward(req, resp);
            } else if ("startCheckin".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                String err = service.startCheckin(id);
                if (err == null) { logDao.log(user.getId(), user.getUsername(), "开启签到，活动ID：" + id); req.setAttribute("msg", "签到已开启，签到码已更新"); }
                else req.setAttribute("msg", err);
                req.setAttribute("myActivities", service.listByPublisher(user.getId()));
                req.getRequestDispatcher("/WEB-INF/views/activity/manage.jsp").forward(req, resp);
            } else if ("end".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                service.endActivity(id);
                logDao.log(user.getId(), user.getUsername(), "结束活动，活动ID：" + id);
                RedirectUtil.redirect(resp, req.getContextPath() + "/leader/activity?action=list", "活动已结束");
            } else if ("archive".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                service.archive(id);
                logDao.log(user.getId(), user.getUsername(), "归档活动，活动ID：" + id);
                RedirectUtil.redirect(resp, req.getContextPath() + "/leader/activity?action=list", "活动已归档");
            } else if ("signList".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Activity a = service.findById(id);
                req.setAttribute("activity", a);
                req.setAttribute("regs", regService.listByActivity(id));
                req.setAttribute("checkedCount", regService.countChecked(id));
                req.getRequestDispatcher("/WEB-INF/views/activity/signList.jsp").forward(req, resp);
            } else {
                resp.sendRedirect(req.getContextPath() + "/leader/activity?action=list");
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "操作失败：" + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        String action = req.getParameter("action");
        try {
            if ("publish".equals(action)) {
                Activity a = buildFromRequest(req);
                a.setClubId(user.getClubId());
                a.setPublisherId(user.getId());
                String err = service.publish(a);
                if (err == null) {
                    logDao.log(user.getId(), user.getUsername(), "发布活动：" + a.getTitle());
                    RedirectUtil.redirect(resp, req.getContextPath() + "/leader/activity?action=list", "发布成功");
                } else {
                    req.setAttribute("msg", err);
                    req.getRequestDispatcher("/WEB-INF/views/activity/publish.jsp").forward(req, resp);
                }
            } else if ("edit".equals(action)) {
                Activity a = buildFromRequest(req);
                a.setId(Integer.parseInt(req.getParameter("id")));
                String err = service.update(a);
                if (err == null) {
                    logDao.log(user.getId(), user.getUsername(), "编辑活动，活动ID：" + a.getId());
                    RedirectUtil.redirect(resp, req.getContextPath() + "/leader/activity?action=list", "修改成功");
                } else {
                    req.setAttribute("msg", err);
                    req.setAttribute("activity", a);
                    req.getRequestDispatcher("/WEB-INF/views/activity/edit.jsp").forward(req, resp);
                }
            } else {
                resp.sendRedirect(req.getContextPath() + "/leader/activity?action=list");
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "操作失败：" + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    private Activity buildFromRequest(HttpServletRequest req) throws ParseException {
        Activity a = new Activity();
        a.setTitle(req.getParameter("title"));
        a.setDescription(req.getParameter("description"));
        a.setLocation(req.getParameter("location"));
        a.setStartTime(DateUtil.parse(req.getParameter("startTime")));
        a.setEndTime(DateUtil.parse(req.getParameter("endTime")));
        a.setRegDeadline(DateUtil.parse(req.getParameter("regDeadline")));
        a.setCapacity(Integer.parseInt(req.getParameter("capacity")));
        return a;
    }
}
