<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="错误 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="inc/header.jsp" %>

<div class="container">
  <div class="card" style="text-align:center;padding:60px 20px;">
    <div style="font-size:56px;">⚠️</div>
    <h1 style="font-size:24px;margin:16px 0;">操作提示</h1>
    <p style="color:var(--muted);margin-bottom:24px;">${error != null ? error : '系统发生错误，请稍后重试'}</p>
    <a href="javascript:history.back()" class="btn btn-secondary">返回上一页</a>
    <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">返回首页</a>
  </div>
</div>

<%@ include file="inc/footer.jsp" %>
