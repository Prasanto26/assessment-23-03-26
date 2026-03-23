<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
  if (session.getAttribute("user") == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }
  request.setAttribute("currentPage", "patients");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>MediCore — Patients</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>
<div class="app-layout">
  <jsp:include page="/WEB-INF/jsp/sidebar.jsp"/>
  <div class="main-content">
    <header class="topbar">
      <div class="topbar-left">
        <span class="topbar-title">Patients</span>
        <span class="topbar-tag">Manage</span>
      </div>
      <div class="topbar-right">
        <a href="${pageContext.request.contextPath}/admin/patients?action=add" class="btn btn-primary btn-sm">+ Add Patient</a>
      </div>
    </header>

    <div class="page-body">
      <jsp:include page="/WEB-INF/jsp/toast.jsp"/>

      <div class="tbl-wrap">
        <c:choose>
          <c:when test="${empty patients}">
            <div class="empty"><div class="ei">◎</div><p>No patients registered yet.</p></div>
          </c:when>
          <c:otherwise>
            <table>
              <thead><tr>
                <th>#</th>
                <th>Name</th>
                <th>Age</th>
                <th>Gender</th>
                <th>Blood Group</th>
                <th>Phone</th>
                <th>Email</th>
                <th>Actions</th>
              </tr></thead>
              <tbody>
                <c:forEach items="${patients}" var="p" varStatus="s">
                  <tr>
                    <td style="color:var(--text-muted)">${s.index + 1}</td>
                    <td>${p.name}</td>
                    <td>${p.age} yrs</td>
                    <td>
                      <c:choose>
                        <c:when test="${p.gender eq 'Male'}"><span class="badge b-cyan">${p.gender}</span></c:when>
                        <c:when test="${p.gender eq 'Female'}"><span class="badge b-violet">${p.gender}</span></c:when>
                        <c:otherwise><span class="badge b-amber">${p.gender}</span></c:otherwise>
                      </c:choose>
                    </td>
                    <td><span class="badge b-rose">${p.bloodGroup}</span></td>
                    <td>${p.phone}</td>
                    <td style="color:var(--text-muted)">${p.email}</td>
                    <td>
                      <div style="display:flex;gap:6px;">
                        <a href="${pageContext.request.contextPath}/admin/patients?action=edit&id=${p.id}"
                           class="btn btn-ghost btn-sm">Edit</a>
                        <a href="${pageContext.request.contextPath}/admin/patients?action=delete&id=${p.id}"
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Delete this patient?')">Delete</a>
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
