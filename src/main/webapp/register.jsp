<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>注册 - 社团活动报名与签到管理系统</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-bg">
  <div class="auth-card" style="max-width:460px;">
    <div class="auth-logo">
      <div class="icon">📝</div>
      <h1>学生注册</h1>
      <p>注册后即可报名参与社团活动</p>
    </div>

    <c:if test="${not empty param.msg}"><div class="alert alert-success">${param.msg}</div></c:if>
    <c:if test="${not empty msg}"><div class="alert alert-error">${msg}</div></c:if>

    <form action="${pageContext.request.contextPath}/register" method="post">
      <div class="form-row">
        <div class="form-group">
          <label>账号 *</label>
          <input type="text" name="username" class="form-control" placeholder="登录账号" required>
        </div>
        <div class="form-group">
          <label>姓名 *</label>
          <input type="text" name="realName" class="form-control" placeholder="真实姓名" required>
        </div>
      </div>
      <div class="form-group">
        <label>密码 *（至少6位）</label>
        <input type="password" name="password" class="form-control" placeholder="请输入密码" required minlength="6">
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>学号</label>
          <input type="text" name="studentNo" class="form-control" placeholder="学号">
        </div>
        <div class="form-group">
          <label>手机号</label>
          <input type="text" name="phone" class="form-control" placeholder="手机号">
        </div>
      </div>
      <button type="submit" class="btn btn-primary btn-block" style="height:44px;font-size:15px;">注 册</button>
    </form>

    <div class="auth-footer">已有账号？<a href="${pageContext.request.contextPath}/login.jsp">返回登录 →</a></div>
  </div>
</div>
</body>
</html>
