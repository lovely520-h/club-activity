<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="发布活动 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container" style="max-width:820px;">
  <h1 class="page-title">发布新活动</h1>
  <p class="page-sub">填写活动信息，发布后学生即可开始报名</p>

  <c:if test="${not empty msg}"><div class="alert alert-error">${msg}</div></c:if>

  <div class="card">
    <form action="${pageContext.request.contextPath}/leader/activity" method="post">
      <input type="hidden" name="action" value="publish">
      <div class="form-group">
        <label>活动名称 *</label>
        <input type="text" name="title" class="form-control" placeholder="例如：Java Web 技术分享会" required value="${activity.title}">
      </div>
      <div class="form-group">
        <label>活动简介</label>
        <textarea name="description" class="form-control" placeholder="简要介绍活动内容...">${activity.description}</textarea>
      </div>
      <div class="form-group">
        <label>活动地点 *</label>
        <input type="text" name="location" class="form-control" placeholder="例如：第三教学楼 301" required value="${activity.location}">
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>开始时间 *</label>
          <input type="datetime-local" name="startTime" class="form-control" required>
        </div>
        <div class="form-group">
          <label>结束时间 *</label>
          <input type="datetime-local" name="endTime" class="form-control" required>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>报名截止时间 *</label>
          <input type="datetime-local" name="regDeadline" class="form-control" required>
          <div class="form-hint">截止时间之后系统将自动关闭报名</div>
        </div>
        <div class="form-group">
          <label>名额上限 *</label>
          <input type="number" name="capacity" class="form-control" min="1" placeholder="例如：50" required value="${activity.capacity}">
          <div class="form-hint">达到上限后系统自动关闭报名</div>
        </div>
      </div>
      <div style="display:flex;gap:10px;margin-top:8px;">
        <button type="submit" class="btn btn-primary">发布活动</button>
        <a href="${pageContext.request.contextPath}/leader/activity?action=list" class="btn btn-secondary">取消</a>
      </div>
    </form>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
