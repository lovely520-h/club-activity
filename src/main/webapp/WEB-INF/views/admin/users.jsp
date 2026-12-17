<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="用户管理 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container">
  <h1 class="page-title">用户管理</h1>
  <p class="page-sub">管理系统中的所有账号</p>
  <c:if test="${not empty param.msg}"><div class="alert alert-success">${param.msg}</div></c:if>

  <div class="card">
    <div class="card-title">👥 账号列表（共 ${users.size()} 个）</div>
    <div class="table-wrap">
      <table class="tbl">
        <thead><tr><th>ID</th><th>账号</th><th>姓名</th><th>角色</th><th>学号</th><th>所属社团</th><th>手机</th><th>状态</th><th>操作</th></tr></thead>
        <tbody>
          <c:forEach var="u" items="${users}">
            <tr>
              <td>#${u.id}</td>
              <td><strong>${u.username}</strong></td>
              <td>${u.realName}</td>
              <td><span class="badge ${u.role eq 'ADMIN' ? 'badge-purple' : u.role eq 'LEADER' ? 'badge-orange' : 'badge-blue'}">${u.roleName}</span></td>
              <td>${u.studentNo}</td>
              <td>${u.clubName}</td>
              <td>${u.phone}</td>
              <td><span class="badge ${u.status eq 1 ? 'badge-green' : 'badge-red'}">${u.status eq 1 ? '正常' : '已禁用'}</span></td>
              <td class="actions">
                <c:if test="${u.id ne loginUser.id}">
                  <a class="btn ${u.status eq 1 ? 'btn-danger' : 'btn-success'} btn-sm" href="${pageContext.request.contextPath}/admin/manage?action=toggleUser&id=${u.id}" onclick="return confirm('确定切换该账号状态？')">${u.status eq 1 ? '禁用' : '启用'}</a>
                </c:if>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
