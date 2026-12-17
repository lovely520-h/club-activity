<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="社团管理 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="../inc/header.jsp" %>

<div class="container">
  <h1 class="page-title">社团管理</h1>
  <p class="page-sub">管理社团账号，审核社团发布活动权限</p>
  <c:if test="${not empty param.msg}"><div class="alert alert-success">${param.msg}</div></c:if>
  <c:if test="${not empty msg}"><div class="alert alert-error">${msg}</div></c:if>

  <div class="card">
    <div class="card-title" style="justify-content:space-between;">
      <span>🏛️ 社团列表（共 ${clubs.size()} 个）</span>
      <button class="btn btn-primary btn-sm" onclick="document.getElementById('createForm').style.display=document.getElementById('createForm').style.display==='none'?'block':'none'">+ 创建社团账号</button>
    </div>

    <div id="createForm" style="display:none;background:#f8fafc;padding:18px;border-radius:8px;margin-bottom:18px;border:1px solid var(--border);">
      <form action="${pageContext.request.contextPath}/admin/manage" method="post">
        <div class="form-row">
          <div class="form-group"><label>社团名称 *</label><input type="text" name="clubName" class="form-control" required></div>
          <div class="form-group"><label>社团简介</label><input type="text" name="desc" class="form-control"></div>
        </div>
        <div class="form-row">
          <div class="form-group"><label>负责人账号 *</label><input type="text" name="leaderUsername" class="form-control" required></div>
          <div class="form-group"><label>负责人姓名</label><input type="text" name="leaderRealName" class="form-control"></div>
        </div>
        <div class="form-group"><label>初始密码</label><input type="text" name="leaderPassword" class="form-control" value="123456"></div>
        <button type="submit" class="btn btn-primary">创建</button>
      </form>
      <div class="form-hint" style="margin-top:8px;">创建后可审核其发布权限；负责人账号默认未通过发布审核。</div>
    </div>

    <div class="table-wrap">
      <table class="tbl">
        <thead><tr><th>ID</th><th>社团名称</th><th>负责人</th><th>成员数</th><th>发布权限</th><th>状态</th><th>操作</th></tr></thead>
        <tbody>
          <c:forEach var="c" items="${clubs}">
            <tr>
              <td>#${c.id}</td>
              <td><strong>${c.name}</strong><div class="form-hint">${c.description}</div></td>
              <td>${c.leaderName}</td>
              <td>${c.memberCount}</td>
              <td>
                <c:choose>
                  <c:when test="${c.publishApproved eq 1}"><span class="badge badge-green">已通过</span></c:when>
                  <c:otherwise><span class="badge badge-orange">未审核</span></c:otherwise>
                </c:choose>
              </td>
              <td><span class="badge ${c.status eq 1 ? 'badge-blue' : 'badge-red'}">${c.status eq 1 ? '正常' : '已停用'}</span></td>
              <td class="actions">
                <c:if test="${c.publishApproved eq 0}">
                  <a class="btn btn-success btn-sm" href="${pageContext.request.contextPath}/admin/manage?action=approve&id=${c.id}">通过审核</a>
                </c:if>
                <c:if test="${c.publishApproved eq 1}">
                  <a class="btn btn-warning btn-sm" href="${pageContext.request.contextPath}/admin/manage?action=revoke&id=${c.id}">撤销权限</a>
                </c:if>
                <a class="btn ${c.status eq 1 ? 'btn-danger' : 'btn-secondary'} btn-sm" href="${pageContext.request.contextPath}/admin/manage?action=toggleClub&id=${c.id}" onclick="return confirm('确定切换社团状态？')">${c.status eq 1 ? '停用' : '启用'}</a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </div>
</div>

<%@ include file="../inc/footer.jsp" %>
