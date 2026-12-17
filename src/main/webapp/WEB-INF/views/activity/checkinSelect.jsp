<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="现场签到 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container">
  <h1 class="page-title">现场签到</h1>
  <p class="page-sub">选择已开启签到的活动，进行表单签到或查看签到码</p>

  <div class="card">
    <div class="card-title">选择活动</div>
    <div class="table-wrap">
      <table class="tbl">
        <thead><tr><th>活动名称</th><th>时间</th><th>签到码</th><th>状态</th><th>操作</th></tr></thead>
        <tbody>
          <c:forEach var="a" items="${myActivities}">
            <c:if test="${a.status eq 'ONGOING' || a.status eq 'PUBLISHED'}">
              <tr>
                <td><strong>${a.title}</strong></td>
                <td><fmt:formatDate value="${a.startTime}" pattern="MM-dd HH:mm"/></td>
                <td><code>${a.checkinCode}</code></td>
                <td><span class="badge ${a.status eq 'ONGOING' ? 'badge-green' : 'badge-blue'}">${a.statusName}</span></td>
                <td><a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/leader/checkin?activityId=${a.id}">进入签到</a></td>
              </tr>
            </c:if>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
