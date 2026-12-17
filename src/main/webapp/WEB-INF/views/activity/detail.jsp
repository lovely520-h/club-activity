<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="pageTitle" value="${activity.title} - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container">
  <p><a href="${pageContext.request.contextPath}/activity">← 返回活动列表</a></p>
  <c:if test="${not empty sessionScope.flash}">
    <div class="alert ${fn:contains(sessionScope.flash, '成功') ? 'alert-success' : 'alert-error'}">${sessionScope.flash}</div>
    <% session.removeAttribute("flash"); %>
  </c:if>

  <div class="detail-grid">
    <div class="card">
      <div style="display:flex;justify-content:space-between;align-items:start;">
        <div>
          <span class="club">🏛️ ${activity.clubName}</span>
          <h1 style="font-size:26px;margin:8px 0;">${activity.title}</h1>
        </div>
        <span class="badge ${activity.status eq 'PUBLISHED' ? 'badge-blue' : activity.status eq 'ONGOING' ? 'badge-green' : 'badge-orange'}">${activity.statusName}</span>
      </div>
      <hr style="border:none;border-top:1px solid var(--border);margin:18px 0;">
      <dl class="detail-info">
        <dt>活动时间</dt><dd><fmt:formatDate value="${activity.startTime}" pattern="yyyy年MM月dd日 HH:mm"/> ~ <fmt:formatDate value="${activity.endTime}" pattern="HH:mm"/></dd>
        <dt>活动地点</dt><dd>📍 ${activity.location}</dd>
        <dt>报名截止</dt><dd><fmt:formatDate value="${activity.regDeadline}" pattern="yyyy年MM月dd日 HH:mm"/></dd>
        <dt>名额上限</dt><dd>${activity.capacity} 人（已报名 ${activity.signupCount} 人）</dd>
        <dt>发布人</dt><dd>${activity.publisherName}</dd>
        <dt>报名状态</dt><dd><span class="badge ${activity.regStatus eq 'OPEN' ? 'badge-green' : 'badge-red'}">${activity.regStatusName}</span></dd>
      </dl>
      <div style="margin-top:20px;">
        <h3 style="font-size:16px;margin-bottom:8px;">活动简介</h3>
        <p style="color:var(--muted);white-space:pre-line;">${activity.description}</p>
      </div>
    </div>

    <div>
      <div class="card">
        <div class="card-title">📝 报名操作</div>
        <c:choose>
          <c:when test="${loginUser.role eq 'STUDENT'}">
            <c:choose>
              <c:when test="${activity.applyStatus eq 'REGISTERED' || activity.applyStatus eq 'CHECKED_IN' || activity.applyStatus eq 'ABSENT'}">
                <div class="alert alert-info">您已报名该活动</div>
                <c:if test="${activity.applyStatus eq 'CHECKED_IN'}"><div class="alert alert-success">✅ 您已签到</div></c:if>
                <c:if test="${activity.applyStatus eq 'REGISTERED' && activity.regStatus eq 'OPEN'}">
                  <form action="${pageContext.request.contextPath}/student/apply" method="post">
                    <input type="hidden" name="action" value="cancel">
                    <input type="hidden" name="activityId" value="${activity.id}">
                    <button type="submit" class="btn btn-secondary btn-block" onclick="return confirm('确定取消报名吗？')">取消报名</button>
                  </form>
                </c:if>
              </c:when>
              <c:when test="${activity.regStatus eq 'CLOSED' || activity.status ne 'PUBLISHED'}">
                <div class="alert alert-error">报名已关闭</div>
              </c:when>
              <c:otherwise>
                <form action="${pageContext.request.contextPath}/student/apply" method="post">
                  <input type="hidden" name="action" value="apply">
                  <input type="hidden" name="activityId" value="${activity.id}">
                  <button type="submit" class="btn btn-primary btn-block" style="height:42px;">立即报名</button>
                </form>
              </c:otherwise>
            </c:choose>
          </c:when>
          <c:otherwise>
            <div class="alert alert-info">仅学生账号可报名活动</div>
          </c:otherwise>
        </c:choose>
      </div>

      <c:if test="${activity.status eq 'ONGOING'}">
        <div class="code-box">
          <div class="hint">现场签到码</div>
          <div class="code">${activity.checkinCode}</div>
          <div class="hint">请到 <a href="${pageContext.request.contextPath}/student/apply?action=my" style="color:#fbbf24;">我的报名</a> 页面输入签到码</div>
        </div>
      </c:if>
    </div>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
