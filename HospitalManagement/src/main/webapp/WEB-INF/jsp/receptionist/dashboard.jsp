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
  <title>MediCore — Receptionist Dashboard</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>
<div class="app-layout">
  <jsp:include page="/WEB-INF/jsp/sidebar.jsp"/>
  <div class="main-content">
    <header class="topbar">
      <div class="topbar-left">
        <span class="topbar-title">Dashboard</span>
        <span class="topbar-tag violet">Receptionist</span>
      </div>
      <div class="topbar-right">
        <a href="${pageContext.request.contextPath}/receptionist/appointments?action=add"
           class="btn btn-primary btn-sm">+ New Appointment</a>
      </div>
    </header>

    <div class="page-body">
      <jsp:include page="/WEB-INF/jsp/toast.jsp"/>

      <!-- Stats -->
      <div class="stats-grid">
        <div class="stat-card c-amber">
          <div class="stat-icon">◷</div>
          <div class="stat-val">${totalAppointments}</div>
          <div class="stat-lbl">Total Appointments</div>
        </div>
        <div class="stat-card c-cyan">
          <div class="stat-icon">◈</div>
          <div class="stat-val">${todayAppointments}</div>
          <div class="stat-lbl">Today's Schedule</div>
        </div>
        <div class="stat-card c-violet">
          <div class="stat-icon">⚕</div>
          <div class="stat-val">${totalDoctors}</div>
          <div class="stat-lbl">Doctors Available</div>
        </div>
        <div class="stat-card c-rose">
          <div class="stat-icon">◎</div>
          <div class="stat-val">${totalPatients}</div>
          <div class="stat-lbl">Registered Patients</div>
        </div>
      </div>

      <!-- Appointments table -->
      <div class="sec-hdr">
        <div class="sec-title">Recent Appointments</div>
        <a href="${pageContext.request.contextPath}/receptionist/appointments" class="btn btn-ghost btn-sm">View All</a>
      </div>
      <div class="tbl-wrap">
        <c:choose>
          <c:when test="${empty appointments}">
            <div class="empty"><div class="ei">◷</div><p>No appointments scheduled.</p></div>
          </c:when>
          <c:otherwise>
            <table>
              <thead><tr>
                <th>Patient</th><th>Doctor</th><th>Specialization</th>
                <th>Date</th><th>Time</th><th>Status</th>
              </tr></thead>
              <tbody>
                <c:forEach items="${appointments}" var="a" end="6">
                  <tr>
                    <td>${a.patientName}</td>
                    <td>${a.doctorName}</td>
                    <td><span class="badge b-violet">${a.specialization}</span></td>
                    <td>${a.appointmentDate}</td>
                    <td>${a.appointmentTime}</td>
                    <td>
                      <c:choose>
                        <c:when test="${a.status eq 'Scheduled'}"><span class="badge b-cyan">Scheduled</span></c:when>
                        <c:when test="${a.status eq 'Completed'}"><span class="badge b-green">Completed</span></c:when>
                        <c:otherwise><span class="badge b-rose">Cancelled</span></c:otherwise>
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
  </div>
</div>
</body>
</html>
