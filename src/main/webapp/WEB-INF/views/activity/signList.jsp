<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="签到名单 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container">
  <p><a href="${pageContext.request.contextPath}/leader/activity?action=list">← 返回活动管理</a></p>
  <h1 class="page-title">签到名单 - ${activity.title}</h1>
  <p class="page-sub">共 ${regs.size()} 人报名，已签到 ${checkedCount} 人</p>

  <div class="card">
    <div class="card-title" style="justify-content:space-between;">
      <span>📋 报名签到明细</span>
      <a class="btn btn-success btn-sm" href="${pageContext.request.contextPath}/leader/export?activityId=${activity.id}">⬇ 导出签到表(CSV)</a>
    </div>
    <div class="table-wrap">
      <table class="tbl">
        <thead><tr><th>学号</th><th>姓名</th><th>账号</th><th>报名时间</th><th>签到状态</th><th>签到方式</th><th>签到时间</th></tr></thead>
        <tbody>
          <c:forEach var="r" items="${regs}">
            <tr>
              <td>${r.studentNo}</td>
              <td><strong>${r.realName}</strong></td>
              <td>${r.username}</td>
              <td><fmt:formatDate value="${r.registerTime}" pattern="MM-dd HH:mm"/></td>
              <td><span class="badge ${r.signStatus eq 'CHECKED_IN' ? 'badge-green' : r.signStatus eq 'ABSENT' ? 'badge-red' : 'badge-blue'}">${r.signStatusName}</span></td>
              <td>${r.checkinTypeName}</td>
              <td><fmt:formatDate value="${r.checkinTime}" pattern="MM-dd HH:mm"/></td>
            </tr>
          </c:forEach>
          <c:if test="${empty regs}"><tr><td colspan="7"><div class="empty">暂无报名记录</div></td></tr></c:if>
        </tbody>
      </table>
    </div>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
