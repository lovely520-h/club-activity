<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="pageTitle" value="我的报名 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container">
  <h1 class="page-title">我的报名</h1>
  <p class="page-sub">查看报名记录，使用签到码或表单完成现场签到</p>

  <c:if test="${not empty sessionScope.flash}">
    <div class="alert ${fn:contains(sessionScope.flash, '成功') ? 'alert-success' : 'alert-error'}">${sessionScope.flash}</div>
    <% session.removeAttribute("flash"); %>
  </c:if>

  <!-- 签到操作区 -->
  <div class="card">
    <div class="card-title">🔑 现场签到</div>
    <div class="form-row">
      <div>
        <form action="${pageContext.request.contextPath}/student/apply" method="post" style="display:flex;gap:8px;">
          <input type="hidden" name="action" value="checkinCode">
          <input type="text" name="code" class="form-control" placeholder="输入负责人公布的签到码" required style="flex:1;">
          <button type="submit" class="btn btn-primary">签到码签到</button>
        </form>
        <div class="form-hint">向现场负责人获取签到码，输入后完成签到</div>
      </div>
    </div>
    <c:if test="${not empty ongoingActs}">
      <hr style="border:none;border-top:1px solid var(--border);margin:16px 0;">
      <div style="font-weight:600;margin-bottom:8px;">或选择活动进行表单签到：</div>
      <div style="display:flex;gap:8px;flex-wrap:wrap;">
        <c:forEach var="a" items="${ongoingActs}">
          <form action="${pageContext.request.contextPath}/student/apply" method="post">
            <input type="hidden" name="action" value="checkinForm">
            <input type="hidden" name="activityId" value="${a.id}">
            <button type="submit" class="btn btn-info btn-sm">${a.title}</button>
          </form>
        </c:forEach>
      </div>
    </c:if>
  </div>

  <!-- 报名记录 -->
  <div class="card">
    <div class="card-title">📋 我的报名记录</div>
    <div class="table-wrap">
      <table class="tbl">
        <thead><tr><th>活动名称</th><th>报名时间</th><th>签到状态</th><th>签到方式</th><th>签到时间</th><th>操作</th></tr></thead>
        <tbody>
          <c:forEach var="r" items="${myRegs}">
            <tr>
              <td><strong>${r.title}</strong></td>
              <td><fmt:formatDate value="${r.registerTime}" pattern="yyyy-MM-dd HH:mm"/></td>
              <td><span class="badge ${r.signStatus eq 'CHECKED_IN' ? 'badge-green' : r.signStatus eq 'ABSENT' ? 'badge-red' : 'badge-blue'}">${r.signStatusName}</span></td>
              <td>${r.checkinTypeName}</td>
              <td><fmt:formatDate value="${r.checkinTime}" pattern="MM-dd HH:mm"/></td>
              <td><a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/activity?action=detail&id=${r.activityId}">详情</a></td>
            </tr>
          </c:forEach>
          <c:if test="${empty myRegs}"><tr><td colspan="6"><div class="empty">您还没有报名任何活动，<a href="${pageContext.request.contextPath}/activity">去逛逛</a></div></td></tr></c:if>
        </tbody>
      </table>
    </div>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
