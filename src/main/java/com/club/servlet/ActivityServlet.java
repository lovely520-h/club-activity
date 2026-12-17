package com.club.servlet;

import com.club.entity.Activity;
import com.club.entity.User;
import com.club.service.ActivityService;
import com.club.util.DateUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.util.List;

/** 活动列表与详情控制器（学生/通用） */
@WebServlet("/activity")
public class ActivityServlet extends HttpServlet {
    private final ActivityService service = new ActivityService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        String action = req.getParameter("action");
        try {
            if ("detail".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Activity a = service.findById(id);
                if (a == null) { req.setAttribute("error", "活动不存在"); req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp); return; }
                if (user != null) a.setApplyStatus(service.findApplyStatus(id, user.getId()));
                req.setAttribute("activity", a);
                req.getRequestDispatcher("/WEB-INF/views/activity/detail.jsp").forward(req, resp);
            } else {
                int uid = user == null ? 0 : user.getId();
                List<Activity> list = service.listVisible(uid);
                req.setAttribute("activities", list);
                req.getRequestDispatcher("/WEB-INF/views/activity/list.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "操作失败：" + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }
}
