<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
  if (session.getAttribute("user") == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }
  request.setAttribute("currentPage", "dashboard");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>MediCore — Admin Dashboard</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>
<div class="app-layout">
  <jsp:include page="/WEB-INF/jsp/sidebar.jsp"/>
  <div class="main-content">
    <header class="topbar">
      <div class="topbar-left">
        <span class="topbar-title">Dashboard</span>
        <span class="topbar-tag">Admin View</span>
      </div>
      <div class="topbar-right">
        <span style="font-size:12px;color:var(--text-muted)">
          <%= new java.text.SimpleDateFormat("EEE, dd MMM yyyy").format(new java.util.Date()) %>
        </span>
      </div>
    </header>

    <div class="page-body">
      <jsp:include page="/WEB-INF/jsp/toast.jsp"/>

      <!-- Stats -->
      <div class="stats-grid">
        <div class="stat-card c-cyan">
          <div class="stat-icon">⚕</div>
          <div class="stat-val">${totalDoctors}</div>
          <div class="stat-lbl">Total Doctors</div>
        </div>
        <div class="stat-card c-violet">
          <div class="stat-icon">◎</div>
          <div class="stat-val">${totalPatients}</div>
          <div class="stat-lbl">Registered Patients</div>
        </div>
        <div class="stat-card c-amber">
          <div class="stat-icon">◷</div>
          <div class="stat-val">${totalAppointments}</div>
          <div class="stat-lbl">Total Appointments</div>
        </div>
        <div class="stat-card c-rose">
          <div class="stat-icon">◈</div>
          <div class="stat-val">${todayAppointments}</div>
          <div class="stat-lbl">Today's Appointments</div>
        </div>
      </div>

      <!-- Two-col grid -->
      <div class="grid-2">
        <!-- Doctors -->
        <div>
          <div class="sec-hdr">
            <div class="sec-title">Doctors</div>
            <a href="${pageContext.request.contextPath}/admin/doctors?action=add" class="btn btn-primary btn-sm">+ Add</a>
          </div>
          <div class="tbl-wrap">
            <c:choose>
              <c:when test="${empty recentDoctors}">
                <div class="empty"><div class="ei">⚕</div><p>No doctors yet</p></div>
              </c:when>
              <c:otherwise>
                <table>
                  <thead><tr>
                    <th>Name</th><th>Specialization</th><th>Status</th>
                  </tr></thead>
                  <tbody>
                    <c:forEach items="${recentDoctors}" var="d" end="4">
                      <tr>
                        <td>${d.name}</td>
                        <td><span class="badge b-violet">${d.specialization}</span></td>
                        <td>
                          <c:choose>
                            <c:when test="${d.available}"><span class="badge b-green">Available</span></c:when>
                            <c:otherwise><span class="badge b-rose">Busy</span></c:otherwise>
                          </c:choose>
                        </td>
                      </tr>
                    </c:forEach>
                  </tbody>
                </table>
              </c:otherwise>
            </c:choose>
          </div>
        </div>

        <!-- Patients -->
        <div>
          <div class="sec-hdr">
            <div class="sec-title">Patients</div>
            <a href="${pageContext.request.contextPath}/admin/patients?action=add" class="btn btn-primary btn-sm">+ Add</a>
          </div>
          <div class="tbl-wrap">
            <c:choose>
              <c:when test="${empty recentPatients}">
                <div class="empty"><div class="ei">◎</div><p>No patients yet</p></div>
              </c:when>
              <c:otherwise>
                <table>
                  <thead><tr>
                    <th>Name</th><th>Age</th><th>Blood</th>
                  </tr></thead>
                  <tbody>
                    <c:forEach items="${recentPatients}" var="p" end="4">
                      <tr>
                        <td>${p.name}</td>
                        <td>${p.age} yrs</td>
                        <td><span class="badge b-rose">${p.bloodGroup}</span></td>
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
  </div>
</div>
</body>
</html>
