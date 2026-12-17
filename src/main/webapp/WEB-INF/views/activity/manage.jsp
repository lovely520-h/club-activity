<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="活动管理 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container">
  <h1 class="page-title">活动管理</h1>
  <p class="page-sub">发布、编辑并管理您社团的活动</p>

  <c:if test="${not empty param.msg}"><div class="alert alert-success">${param.msg}</div></c:if>
  <c:if test="${not empty msg}"><div class="alert alert-error">${msg}</div></c:if>

  <div class="card">
    <div class="card-title" style="justify-content:space-between;">
      <span>📋 我发布的活动</span>
      <a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/leader/activity?action=publishPage">+ 发布新活动</a>
    </div>
    <div class="table-wrap">
      <table class="tbl">
        <thead><tr><th>ID</th><th>活动名称</th><th>时间</th><th>地点</th><th>报名</th><th>签到码</th><th>状态</th><th>操作</th></tr></thead>
        <tbody>
          <c:forEach var="a" items="${myActivities}">
            <tr>
              <td>#${a.id}</td>
              <td><strong>${a.title}</strong></td>
              <td><fmt:formatDate value="${a.startTime}" pattern="MM-dd HH:mm"/></td>
              <td>${a.location}</td>
              <td>${a.signupCount}/${a.capacity}</td>
              <td><code>${a.checkinCode}</code></td>
              <td><span class="badge ${a.status eq 'PUBLISHED' ? 'badge-blue' : a.status eq 'ONGOING' ? 'badge-green' : a.status eq 'ENDED' ? 'badge-orange' : 'badge-gray'}">${a.statusName}</span></td>
              <td class="actions">
                <c:if test="${a.status eq 'PUBLISHED'}">
                  <a class="btn btn-success btn-sm" href="${pageContext.request.contextPath}/leader/activity?action=startCheckin&id=${a.id}" onclick="return confirm('开启签到后报名将停止，签到码会更新。确定开启？')">开启签到</a>
                  <a class="btn btn-warning btn-sm" href="${pageContext.request.contextPath}/leader/activity?action=editPage&id=${a.id}">编辑</a>
                </c:if>
                <a class="btn btn-info btn-sm" href="${pageContext.request.contextPath}/leader/activity?action=signList&id=${a.id}">名单</a>
                <c:if test="${a.status eq 'ONGOING'}">
                  <a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/leader/checkin?activityId=${a.id}">签到</a>
                  <a class="btn btn-warning btn-sm" href="${pageContext.request.contextPath}/leader/activity?action=end&id=${a.id}">结束</a>
                </c:if>
                <c:if test="${a.status eq 'ENDED'}">
                  <a class="btn btn-secondary btn-sm" href="${pageContext.request.contextPath}/leader/activity?action=archive&id=${a.id}">归档</a>
                </c:if>
              </td>
            </tr>
          </c:forEach>
          <c:if test="${empty myActivities}"><tr><td colspan="8"><div class="empty">暂无活动</div></td></tr></c:if>
        </tbody>
      </table>
    </div>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
