package com.club.servlet;

import com.club.entity.Activity;
import com.club.entity.User;
import com.club.service.ActivityService;
import com.club.service.RegistrationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/** 负责人现场签到控制器：表单签到、标记缺席 */
@WebServlet("/leader/checkin")
public class CheckinServlet extends HttpServlet {
    private final RegistrationService regService = new RegistrationService();
    private final ActivityService activityService = new ActivityService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        String idStr = req.getParameter("activityId");
        try {
            if (idStr == null || idStr.isEmpty()) {
                // 列出可签到的活动（进行中/报名中）
                req.setAttribute("myActivities", activityService.listByPublisher(user.getId()));
                req.getRequestDispatcher("/WEB-INF/views/activity/checkinSelect.jsp").forward(req, resp);
                return;
            }
            int id = Integer.parseInt(idStr);
            Activity a = activityService.findById(id);
            req.setAttribute("activity", a);
            req.setAttribute("regs", regService.listByActivity(id));
            req.getRequestDispatcher("/WEB-INF/views/activity/checkin.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "操作失败");
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        String action = req.getParameter("action");
        int activityId = Integer.parseInt(req.getParameter("activityId"));
        try {
            if ("sign".equals(action)) {
                int userId = Integer.parseInt(req.getParameter("userId"));
                String err = regService.checkinByForm(activityId, userId, user.getUsername(), true);
                req.getSession().setAttribute("flash", err == null ? "签到成功" : err);
            } else if ("absent".equals(action)) {
                int userId = Integer.parseInt(req.getParameter("userId"));
                regService.markAbsent(activityId, userId);
                req.getSession().setAttribute("flash", "已标记为缺席");
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("flash", "操作失败");
        }
        resp.sendRedirect(req.getContextPath() + "/leader/checkin?activityId=" + activityId);
    }
}
