<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>登录 - 社团活动报名与签到管理系统</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-bg">
  <div class="auth-card">
    <div class="auth-logo">
      <div class="icon">🎯</div>
      <h1>社团活动报名与签到管理系统</h1>
      <p>Club Activity Management System</p>
    </div>

    <c:if test="${not empty param.msg}">
      <div class="alert alert-success">${param.msg}</div>
    </c:if>
    <c:if test="${not empty msg}">
      <div class="alert alert-error">${msg}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">
      <div class="form-group">
        <label>账号</label>
        <input type="text" name="username" class="form-control" placeholder="请输入账号" required autofocus>
      </div>
      <div class="form-group">
        <label>密码</label>
        <input type="password" name="password" class="form-control" placeholder="请输入密码" required>
      </div>
      <button type="submit" class="btn btn-primary btn-block" style="height:44px;font-size:15px;">登 录</button>
    </form>

    <div class="auth-footer">
      还没有账号？<a href="${pageContext.request.contextPath}/register.jsp">立即注册 →</a>
    </div>
    <div class="demo-account">
      <b>演示账号</b>（密码均为 123456）<br>
      管理员：admin　｜　负责人：leader1、leader2　｜　学生：stu1 ~ stu4
    </div>
  </div>
</div>
</body>
</html>
