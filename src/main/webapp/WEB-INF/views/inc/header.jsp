<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
  Object _u = session.getAttribute("loginUser");
  com.club.entity.User _user = (com.club.entity.User) _u;
  String _role = _user == null ? "" : _user.getRole();
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>${pageTitle != null ? pageTitle : '社团活动报名与签到管理系统'}</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
  <div class="nav-inner">
    <a href="${pageContext.request.contextPath}/home" class="brand"><span class="logo">🎯</span> 社团活动管理平台</a>
    <div class="nav-menu">
      <a href="${pageContext.request.contextPath}/home">首页</a>
      <c:if test="${_role eq 'STUDENT' || _role eq 'LEADER' || _role eq 'ADMIN'}">
        <a href="${pageContext.request.contextPath}/activity">活动列表</a>
      </c:if>
      <c:if test="${_role eq 'STUDENT'}">
        <a href="${pageContext.request.contextPath}/student/apply?action=my">我的报名</a>
      </c:if>
      <c:if test="${_role eq 'LEADER'}">
        <a href="${pageContext.request.contextPath}/leader/activity?action=list">活动管理</a>
        <a href="${pageContext.request.contextPath}/leader/checkin">现场签到</a>
      </c:if>
      <c:if test="${_role eq 'ADMIN'}">
        <a href="${pageContext.request.contextPath}/admin/manage?action=clubs">社团管理</a>
        <a href="${pageContext.request.contextPath}/admin/manage?action=users">用户管理</a>
        <a href="${pageContext.request.contextPath}/admin/manage?action=logs">操作日志</a>
      </c:if>
    </div>
    <div class="nav-user">
      <span class="u-name">👤 ${_user.realName}</span>
      <span class="role-badge">${_user.roleName}</span>
      <a href="${pageContext.request.contextPath}/logout">退出</a>
    </div>
  </div>
</nav>
