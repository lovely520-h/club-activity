package com.club.servlet;

import com.club.entity.Activity;
import com.club.entity.Registration;
import com.club.entity.User;
import com.club.service.ActivityService;
import com.club.service.RegistrationService;
import com.club.util.DateUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.util.List;

/** 导出签到表控制器（CSV / UTF-8 BOM，Excel 可直接打开） */
@WebServlet("/leader/export")
public class ExportServlet extends HttpServlet {
    private final RegistrationService regService = new RegistrationService();
    private final ActivityService activityService = new ActivityService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("loginUser");
        int activityId = Integer.parseInt(req.getParameter("activityId"));
        Activity a;
        List<Registration> regs;
        try {
            a = activityService.findById(activityId);
            regs = regService.listByActivity(activityId);
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "导出失败");
            return;
        }

        String filename = "签到表_" + a.getTitle().replaceAll("[\\\\/:*?\"<>|]", "") + ".csv";
        resp.setContentType("text/csv; charset=UTF-8");
        resp.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" +
                URLEncoder.encode(filename, "UTF-8"));

        // 写入 BOM，保证 Excel 正确识别中文
        java.io.OutputStream os = resp.getOutputStream();
        os.write(new byte[]{(byte) 0xEF, (byte) 0xBB, (byte) 0xBF});
        os.flush();

        PrintWriter pw = new PrintWriter(new OutputStreamWriter(os, "UTF-8"));
        pw.println("活动名称,学号,姓名,账号,报名时间,签到状态,签到方式,签到时间");
        for (Registration r : regs) {
            pw.println(String.join(",",
                    s(a.getTitle()), s(r.getStudentNo()), s(r.getRealName()), s(r.getUsername()),
                    s(DateUtil.format(r.getRegisterTime())), s(r.getSignStatusName()),
                    s(r.getCheckinTypeName()), s(DateUtil.format(r.getCheckinTime()))));
        }
        pw.flush();
        pw.close();
    }

    private String s(String v) { return v == null ? "" : "\"" + v.replace("\"", "\"\"") + "\""; }
}
