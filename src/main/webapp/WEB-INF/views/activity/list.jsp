<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="活动列表 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container">
  <h1 class="page-title">活动列表</h1>
  <p class="page-sub">浏览并报名各社团发布的活动</p>

  <div class="act-grid">
    <c:forEach var="a" items="${activities}">
      <div class="act-card">
        <div class="head">
          <div style="display:flex;justify-content:space-between;align-items:start;">
            <span class="club">🏛️ ${a.clubName}</span>
            <span class="badge ${a.status eq 'PUBLISHED' ? 'badge-blue' : a.status eq 'ONGOING' ? 'badge-green' : 'badge-orange'}">${a.statusName}</span>
          </div>
          <h3>${a.title}</h3>
          <div class="meta">
            <span>🕐 <fmt:formatDate value="${a.startTime}" pattern="yyyy-MM-dd HH:mm"/> ~ <fmt:formatDate value="${a.endTime}" pattern="HH:mm"/></span>
            <span>📍 ${a.location}</span>
            <span>⏰ 报名截止：<fmt:formatDate value="${a.regDeadline}" pattern="yyyy-MM-dd HH:mm"/></span>
          </div>
        </div>
        <div class="foot">
          <span class="capacity">
            <c:choose>
              <c:when test="${a.regStatus eq 'CLOSED'}"><span class="badge badge-red">报名已关闭</span></c:when>
              <c:otherwise>名额 <b>${a.signupCount}</b> / ${a.capacity}</c:otherwise>
            </c:choose>
          </span>
          <a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/activity?action=detail&id=${a.id}">查看详情</a>
        </div>
      </div>
    </c:forEach>
    <c:if test="${empty activities}"><div class="empty"><div class="icon">📭</div><p>暂无活动</p></div></c:if>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
