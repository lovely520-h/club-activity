<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="编辑活动 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container" style="max-width:820px;">
  <h1 class="page-title">编辑活动</h1>
  <p class="page-sub">修改活动 #${activity.id} 的基本信息</p>

  <c:if test="${not empty msg}"><div class="alert alert-error">${msg}</div></c:if>

  <div class="card">
    <form action="${pageContext.request.contextPath}/leader/activity" method="post">
      <input type="hidden" name="action" value="edit">
      <input type="hidden" name="id" value="${activity.id}">
      <div class="form-group">
        <label>活动名称 *</label>
        <input type="text" name="title" class="form-control" value="${activity.title}" required>
      </div>
      <div class="form-group">
        <label>活动简介</label>
        <textarea name="description" class="form-control">${activity.description}</textarea>
      </div>
      <div class="form-group">
        <label>活动地点 *</label>
        <input type="text" name="location" class="form-control" value="${activity.location}" required>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>开始时间 *</label>
          <input type="datetime-local" name="startTime" class="form-control" value="${startStr}" required>
        </div>
        <div class="form-group">
          <label>结束时间 *</label>
          <input type="datetime-local" name="endTime" class="form-control" value="${endStr}" required>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>报名截止时间 *</label>
          <input type="datetime-local" name="regDeadline" class="form-control" value="${deadlineStr}" required>
        </div>
        <div class="form-group">
          <label>名额上限 *</label>
          <input type="number" name="capacity" class="form-control" min="1" value="${activity.capacity}" required>
        </div>
      </div>
      <div style="display:flex;gap:10px;margin-top:8px;">
        <button type="submit" class="btn btn-primary">保存修改</button>
        <a href="${pageContext.request.contextPath}/leader/activity?action=list" class="btn btn-secondary">取消</a>
      </div>
    </form>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
