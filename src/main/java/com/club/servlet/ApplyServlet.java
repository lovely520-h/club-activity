package com.club.servlet;

import com.club.entity.User;
import com.club.service.ActivityService;
import com.club.service.RegistrationService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/** 学生报名与签到控制器 */
@WebServlet("/student/apply")
public class ApplyServlet extends HttpServlet {
    private final RegistrationService service = new RegistrationService();
    private final ActivityService activityService = new ActivityService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        String action = req.getParameter("action");
        String redirect = req.getContextPath() + "/student/apply?action=my";

        try {
            if ("apply".equals(action)) {
                int activityId = Integer.parseInt(req.getParameter("activityId"));
                String err = service.apply(activityId, user.getId(), user.getUsername());
                req.getSession().setAttribute("flash", err == null ? "报名成功！" : err);
            } else if ("cancel".equals(action)) {
                int activityId = Integer.parseInt(req.getParameter("activityId"));
                String err = service.cancel(activityId, user.getId(), user.getUsername());
                req.getSession().setAttribute("flash", err == null ? "已取消报名" : err);
            } else if ("checkinCode".equals(action)) {
                String code = req.getParameter("code");
                String err = service.checkinByCode(code, user.getId(), user.getUsername());
                req.getSession().setAttribute("flash", err == null ? "签到成功！" : err);
            } else if ("checkinForm".equals(action)) {
                int activityId = Integer.parseInt(req.getParameter("activityId"));
                String err = service.checkinByForm(activityId, user.getId(), user.getUsername(), false);
                req.getSession().setAttribute("flash", err == null ? "签到成功！" : err);
            }
            resp.sendRedirect(redirect);
        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("flash", "操作失败：" + e.getMessage());
            resp.sendRedirect(redirect);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        String action = req.getParameter("action");
        try {
            if ("my".equals(action)) {
                req.setAttribute("myRegs", service.listByUser(user.getId()));
                req.setAttribute("ongoingActs", activityService.listOngoing());
                req.getRequestDispatcher("/WEB-INF/views/registration/my.jsp").forward(req, resp);
            } else {
                resp.sendRedirect(req.getContextPath() + "/activity");
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "操作失败：" + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }
}
