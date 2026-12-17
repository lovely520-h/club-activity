<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="操作日志 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container">
  <h1 class="page-title">操作日志</h1>
  <p class="page-sub">系统关键操作记录（最近 100 条）</p>

  <div class="card">
    <div class="table-wrap">
      <table class="tbl">
        <thead><tr><th>ID</th><th>操作人</th><th>操作内容</th><th>时间</th></tr></thead>
        <tbody>
          <c:forEach var="l" items="${logs}">
            <tr><td>#${l.id}</td><td>${l.operator}</td><td>${l.action}</td><td><fmt:formatDate value="${l.createTime}" pattern="yyyy-MM-dd HH:mm:ss"/></td></tr>
          </c:forEach>
          <c:if test="${empty logs}"><tr><td colspan="4"><div class="empty">暂无日志</div></td></tr></c:if>
        </tbody>
      </table>
    </div>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
