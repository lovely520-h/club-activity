package com.club.servlet;

import com.club.entity.Activity;
import com.club.entity.User;
import com.club.service.ActivityService;
import com.club.service.ClubService;
import com.club.service.RegistrationService;
import com.club.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/** 首页/仪表盘控制器：按角色展示不同数据 */
@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private final UserService userService = new UserService();
    private final ClubService clubService = new ClubService();
    private final ActivityService activityService = new ActivityService();
    private final RegistrationService registrationService = new RegistrationService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        try {
            if ("ADMIN".equals(user.getRole())) {
                req.setAttribute("userCount", userService.countAll());
                req.setAttribute("studentCount", userService.countStudents());
                req.setAttribute("clubCount", clubService.countAll());
                req.setAttribute("pendingCount", clubService.countPending());
                req.setAttribute("activityCount", activityService.countAll());
            } else if ("LEADER".equals(user.getRole())) {
                List<Activity> acts = activityService.listByPublisher(user.getId());
                req.setAttribute("myActivities", acts);
                int signup = 0;
                for (Activity a : acts) if (a.getSignupCount() != null) signup += a.getSignupCount();
                req.setAttribute("totalSignup", signup);
            } else {
                List<Activity> acts = activityService.listVisible(user.getId());
                req.setAttribute("activities", acts);
                req.setAttribute("myRegs", registrationService.listByUser(user.getId()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req, resp);
    }
}
