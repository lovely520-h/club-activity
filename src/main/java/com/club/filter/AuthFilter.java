package com.club.filter;

import com.club.entity.User;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 权限认证过滤器
 * 1) 未登录用户访问受保护资源时跳转到登录页
 * 2) 按 URL 前缀进行角色拦截：/student/* 仅学生，/leader/* 仅负责人，/admin/* 仅管理员
 * 公开资源（登录、注册、静态资源）通过白名单放行
 */
public class AuthFilter implements Filter {

    private Set<String> publicPrefixes;

    @Override
    public void init(FilterConfig filterConfig) {
        publicPrefixes = new HashSet<>(Arrays.asList(
                "/login", "/logout", "/register", "/index.jsp", "/login.jsp",
                "/register.jsp", "/css/", "/js/", "/static/"
        ));
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String path = req.getRequestURI().substring(req.getContextPath().length());

        boolean isPublic = false;
        for (String prefix : publicPrefixes) {
            if (path.startsWith(prefix)) { isPublic = true; break; }
        }
        if (isPublic) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("loginUser");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp?msg=" + java.net.URLEncoder.encode("请先登录", "UTF-8"));
            return;
        }

        // 角色路径拦截
        String required = null;
        if (path.startsWith("/student/")) required = "STUDENT";
        else if (path.startsWith("/leader/")) required = "LEADER";
        else if (path.startsWith("/admin/")) required = "ADMIN";

        if (required != null && !required.equals(user.getRole())) {
            req.setAttribute("error", "无权访问该资源，您的角色为：" + user.getRoleName());
            req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}
