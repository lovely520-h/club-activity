<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="首页 - 社团活动报名与签到管理系统" scope="request"/>
<%@ include file="inc/header.jsp" %>

<div class="container">
  <h1 class="page-title">欢迎回来，${loginUser.realName} 👋</h1>
  <p class="page-sub">当前身份：<strong>${loginUser.roleName}</strong>　·　今天是 <fmt:formatDate value="<%=new java.util.Date()%>" pattern="yyyy年MM月dd日"/></p>

  <c:if test="${not empty param.msg}"><div class="alert alert-success">${param.msg}</div></c:if>

  <!-- ========== 管理员首页 ========== -->
  <c:if test="${loginUser.role eq 'ADMIN'}">
    <div class="stats">
      <div class="stat"><div class="icon bg-blue">👥</div><div><div class="num">${userCount}</div><div class="label">用户总数</div></div></div>
      <div class="stat"><div class="icon bg-green">🎓</div><div><div class="num">${studentCount}</div><div class="label">学生人数</div></div></div>
      <div class="stat"><div class="icon bg-purple">🏛️</div><div><div class="num">${clubCount}</div><div class="label">社团数量</div></div></div>
      <div class="stat"><div class="icon bg-orange">📅</div><div><div class="num">${activityCount}</div><div class="label">活动总数</div></div></div>
    </div>
    <div class="card">
      <div class="card-title">⚡ 快捷操作</div>
      <div style="display:flex;gap:12px;flex-wrap:wrap;">
        <a class="btn btn-warning" href="${pageContext.request.contextPath}/admin/manage?action=clubs">待审核社团（${pendingCount}）</a>
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/admin/manage?action=clubs">社团管理</a>
        <a class="btn btn-info" href="${pageContext.request.contextPath}/admin/manage?action=users">用户管理</a>
        <a class="btn btn-secondary" href="${pageContext.request.contextPath}/admin/manage?action=logs">操作日志</a>
      </div>
    </div>
  </c:if>

  <!-- ========== 负责人首页 ========== -->
  <c:if test="${loginUser.role eq 'LEADER'}">
    <div class="stats">
      <div class="stat"><div class="icon bg-blue">📅</div><div><div class="num">${myActivities.size()}</div><div class="label">我发布的活动</div></div></div>
      <div class="stat"><div class="icon bg-green">📝</div><div><div class="num">${totalSignup}</div><div class="label">累计报名人次</div></div></div>
    </div>
    <div class="card">
      <div class="card-title" style="justify-content:space-between;">
        <span>📋 我的活动</span>
        <a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/leader/activity?action=publishPage">+ 发布活动</a>
      </div>
      <div class="table-wrap">
        <table class="tbl">
          <thead><tr><th>活动名称</th><th>时间</th><th>地点</th><th>报名</th><th>状态</th><th>操作</th></tr></thead>
          <tbody>
            <c:forEach var="a" items="${myActivities}">
              <tr>
                <td><strong>${a.title}</strong></td>
                <td><fmt:formatDate value="${a.startTime}" pattern="MM-dd HH:mm"/></td>
                <td>${a.location}</td>
                <td>${a.signupCount} / ${a.capacity}</td>
                <td><span class="badge ${a.status eq 'PUBLISHED' ? 'badge-blue' : a.status eq 'ONGOING' ? 'badge-green' : a.status eq 'ENDED' ? 'badge-orange' : 'badge-gray'}">${a.statusName}</span></td>
                <td class="actions"><a class="btn btn-info btn-sm" href="${pageContext.request.contextPath}/leader/activity?action=signList&id=${a.id}">名单</a></td>
              </tr>
            </c:forEach>
            <c:if test="${empty myActivities}"><tr><td colspan="6"><div class="empty">暂无活动，点击右上角发布活动</div></td></tr></c:if>
          </tbody>
        </table>
      </div>
    </div>
  </c:if>

  <!-- ========== 学生首页 ========== -->
  <c:if test="${loginUser.role eq 'STUDENT'}">
    <div class="stats">
      <div class="stat"><div class="icon bg-blue">📅</div><div><div class="num">${activities.size()}</div><div class="label">可报名活动</div></div></div>
      <div class="stat"><div class="icon bg-green">✅</div><div><div class="num">${myRegs.size()}</div><div class="label">我的报名</div></div></div>
    </div>
    <div class="card">
      <div class="card-title" style="justify-content:space-between;">
        <span>🔥 最新活动</span>
        <a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/activity">查看全部</a>
      </div>
      <div class="act-grid">
        <c:forEach var="a" items="${activities}" begin="0" end="2">
          <div class="act-card">
            <div class="head">
              <span class="club">🏛️ ${a.clubName}</span>
              <h3>${a.title}</h3>
              <div class="meta">
                <span>🕐 <fmt:formatDate value="${a.startTime}" pattern="yyyy-MM-dd HH:mm"/></span>
                <span>📍 ${a.location}</span>
              </div>
            </div>
            <div class="foot">
              <span class="capacity">名额 <b>${a.signupCount}</b> / ${a.capacity}</span>
              <a class="btn btn-primary btn-sm" href="${pageContext.request.contextPath}/activity?action=detail&id=${a.id}">查看详情</a>
            </div>
          </div>
        </c:forEach>
        <c:if test="${empty activities}"><div class="empty">暂无活动</div></c:if>
      </div>
    </div>
  </c:if>
</div>

<%@ include file="inc/footer.jsp" %>
