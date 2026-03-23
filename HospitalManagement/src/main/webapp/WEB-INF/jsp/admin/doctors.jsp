<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
  if (session.getAttribute("user") == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }
  request.setAttribute("currentPage", "doctors");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>MediCore — Doctors</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>
<div class="app-layout">
  <jsp:include page="/WEB-INF/jsp/sidebar.jsp"/>
  <div class="main-content">
    <header class="topbar">
      <div class="topbar-left">
        <span class="topbar-title">Doctors</span>
        <span class="topbar-tag violet">Manage</span>
      </div>
      <div class="topbar-right">
        <a href="${pageContext.request.contextPath}/admin/doctors?action=add" class="btn btn-primary btn-sm">+ Add Doctor</a>
      </div>
    </header>

    <div class="page-body">
      <jsp:include page="/WEB-INF/jsp/toast.jsp"/>

      <div class="tbl-wrap">
        <c:choose>
          <c:when test="${empty doctors}">
            <div class="empty"><div class="ei">⚕</div><p>No doctors registered yet.</p></div>
          </c:when>
          <c:otherwise>
            <table>
              <thead><tr>
                <th>#</th>
                <th>Name</th>
                <th>Specialization</th>
                <th>Experience</th>
                <th>Phone</th>
                <th>Email</th>
                <th>Status</th>
                <th>Actions</th>
              </tr></thead>
              <tbody>
                <c:forEach items="${doctors}" var="d" varStatus="s">
                  <tr>
                    <td style="color:var(--text-muted)">${s.index + 1}</td>
                    <td>${d.name}</td>
                    <td><span class="badge b-violet">${d.specialization}</span></td>
                    <td>${d.experienceYears} yrs</td>
                    <td>${d.phone}</td>
                    <td style="color:var(--text-muted)">${d.email}</td>
                    <td>
                      <c:choose>
                        <c:when test="${d.available}"><span class="badge b-green">Available</span></c:when>
                        <c:otherwise><span class="badge b-rose">Busy</span></c:otherwise>
                      </c:choose>
                    </td>
                    <td>
                      <div style="display:flex;gap:6px;">
                        <a href="${pageContext.request.contextPath}/admin/doctors?action=edit&id=${d.id}"
                           class="btn btn-ghost btn-sm">Edit</a>
                        <a href="${pageContext.request.contextPath}/admin/doctors?action=delete&id=${d.id}"
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Delete this doctor?')">Delete</a>
                      </div>
                    </td>
                  </tr>
                </c:forEach>
              </tbody>
            </table>
          </c:otherwise>
        </c:choose>
      </div>
    </div>
  </div>
</div>
</body>
</html>
