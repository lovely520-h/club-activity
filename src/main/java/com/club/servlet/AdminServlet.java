package com.club.servlet;

import com.club.dao.AuditLogDao;
import com.club.entity.User;
import com.club.service.ClubService;
import com.club.service.UserService;

import com.club.util.RedirectUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/** 管理员控制器：管理社团账号、审核发布权限、查看日志 */
@WebServlet("/admin/manage")
public class AdminServlet extends HttpServlet {
    private final UserService userService = new UserService();
    private final ClubService clubService = new ClubService();
    private final AuditLogDao logDao = new AuditLogDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("users".equals(action)) {
                req.setAttribute("users", userService.listAll());
                req.getRequestDispatcher("/WEB-INF/views/admin/users.jsp").forward(req, resp);
            } else if ("clubs".equals(action)) {
                req.setAttribute("clubs", clubService.listAll());
                req.getRequestDispatcher("/WEB-INF/views/admin/clubs.jsp").forward(req, resp);
            } else if ("logs".equals(action)) {
                req.setAttribute("logs", logDao.listAll());
                req.getRequestDispatcher("/WEB-INF/views/admin/logs.jsp").forward(req, resp);
            } else if ("toggleUser".equals(action)) {
                User op = (User) req.getSession().getAttribute("loginUser");
                int id = Integer.parseInt(req.getParameter("id"));
                userService.toggleStatus(id);
                logDao.log(op.getId(), op.getUsername(), "切换用户状态，用户ID：" + id);
                RedirectUtil.redirect(resp, req.getContextPath() + "/admin/manage?action=users", "操作成功");
            } else if ("toggleClub".equals(action)) {
                User op = (User) req.getSession().getAttribute("loginUser");
                int id = Integer.parseInt(req.getParameter("id"));
                clubService.toggleStatus(id);
                logDao.log(op.getId(), op.getUsername(), "切换社团状态，社团ID：" + id);
                RedirectUtil.redirect(resp, req.getContextPath() + "/admin/manage?action=clubs", "操作成功");
            } else if ("approve".equals(action)) {
                User op = (User) req.getSession().getAttribute("loginUser");
                int id = Integer.parseInt(req.getParameter("id"));
                clubService.approve(id);
                logDao.log(op.getId(), op.getUsername(), "通过社团发布权限，社团ID：" + id);
                RedirectUtil.redirect(resp, req.getContextPath() + "/admin/manage?action=clubs", "已通过审核");
            } else if ("revoke".equals(action)) {
                User op = (User) req.getSession().getAttribute("loginUser");
                int id = Integer.parseInt(req.getParameter("id"));
                clubService.revoke(id);
                logDao.log(op.getId(), op.getUsername(), "撤销社团发布权限，社团ID：" + id);
                RedirectUtil.redirect(resp, req.getContextPath() + "/admin/manage?action=clubs", "已撤销权限");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/manage?action=clubs");
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "操作失败：" + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User op = (User) req.getSession().getAttribute("loginUser");
        String clubName = req.getParameter("clubName");
        String desc = req.getParameter("desc");
        String leaderUsername = req.getParameter("leaderUsername");
        String leaderPassword = req.getParameter("leaderPassword");
        String leaderRealName = req.getParameter("leaderRealName");
        String err = clubService.createClubAccount(clubName, desc, leaderUsername, leaderPassword, leaderRealName);
        if (err == null) {
            logDao.log(op.getId(), op.getUsername(), "创建社团账号：" + clubName);
            RedirectUtil.redirect(resp, req.getContextPath() + "/admin/manage?action=clubs", "创建成功");
        } else {
            req.setAttribute("msg", err);
            try { req.setAttribute("clubs", clubService.listAll()); } catch (Exception ignored) {}
            req.getRequestDispatcher("/WEB-INF/views/admin/clubs.jsp").forward(req, resp);
        }
    }
}
