<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="pageTitle" value="签到管理 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container">
  <p><a href="${pageContext.request.contextPath}/leader/checkin">← 选择其他活动</a></p>
  <h1 class="page-title">现场签到 - ${activity.title}</h1>
  <p class="page-sub">支持签到码签到与负责人表单签到</p>

  <c:if test="${not empty sessionScope.flash}">
    <div class="alert ${fn:contains(sessionScope.flash, '成功') ? 'alert-success' : 'alert-error'}">${sessionScope.flash}</div>
    <% session.removeAttribute("flash"); %>
  </c:if>

  <div class="detail-grid">
    <div class="card">
      <div class="card-title">📋 报名名单（点击签到/缺席）</div>
      <div class="table-wrap">
        <table class="tbl">
          <thead><tr><th>学号</th><th>姓名</th><th>当前状态</th><th>操作</th></tr></thead>
          <tbody>
            <c:forEach var="r" items="${regs}">
              <tr>
                <td>${r.studentNo}</td>
                <td><strong>${r.realName}</strong></td>
                <td><span class="badge ${r.signStatus eq 'CHECKED_IN' ? 'badge-green' : r.signStatus eq 'ABSENT' ? 'badge-red' : 'badge-blue'}">${r.signStatusName}</span></td>
                <td class="actions">
                  <c:if test="${r.signStatus ne 'CHECKED_IN'}">
                    <form action="${pageContext.request.contextPath}/leader/checkin" method="post" style="display:inline;">
                      <input type="hidden" name="action" value="sign">
                      <input type="hidden" name="activityId" value="${activity.id}">
                      <input type="hidden" name="userId" value="${r.userId}">
                      <button type="submit" class="btn btn-success btn-sm">签到</button>
                    </form>
                  </c:if>
                  <c:if test="${r.signStatus eq 'REGISTERED'}">
                    <form action="${pageContext.request.contextPath}/leader/checkin" method="post" style="display:inline;">
                      <input type="hidden" name="action" value="absent">
                      <input type="hidden" name="activityId" value="${activity.id}">
                      <input type="hidden" name="userId" value="${r.userId}">
                      <button type="submit" class="btn btn-danger btn-sm" onclick="return confirm('标记缺席？')">缺席</button>
                    </form>
                  </c:if>
                </td>
              </tr>
            </c:forEach>
            <c:if test="${empty regs}"><tr><td colspan="4"><div class="empty">暂无报名记录</div></td></tr></c:if>
          </tbody>
        </table>
      </div>
    </div>
    <div>
      <div class="code-box">
        <div class="hint">现场签到码（学生输入此码签到）</div>
        <div class="code">${activity.checkinCode}</div>
        <div class="hint">状态：${activity.statusName}</div>
      </div>
      <div class="card" style="margin-top:16px;">
        <div class="card-title">💡 说明</div>
        <p style="color:var(--muted);font-size:13px;">
          学生可在「我的报名」页面输入上方签到码完成签到（签到方式：签到码）。<br><br>
          负责人也可在本页点击名单中的「签到」按钮，为学生完成表单签到。
        </p>
        <a class="btn btn-info btn-sm" style="margin-top:10px;" href="${pageContext.request.contextPath}/leader/activity?action=signList&id=${activity.id}">查看完整名单</a>
      </div>
    </div>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
