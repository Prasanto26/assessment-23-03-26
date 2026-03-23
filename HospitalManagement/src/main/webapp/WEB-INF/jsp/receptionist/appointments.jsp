<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
  if (session.getAttribute("user") == null) { response.sendRedirect(request.getContextPath() + "/login"); return; }
  request.setAttribute("currentPage", "appointments");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>MediCore — Appointments</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>
<div class="app-layout">
  <jsp:include page="/WEB-INF/jsp/sidebar.jsp"/>
  <div class="main-content">
    <header class="topbar">
      <div class="topbar-left">
        <span class="topbar-title">Appointments</span>
        <span class="topbar-tag">Manage</span>
      </div>
      <div class="topbar-right">
        <a href="${pageContext.request.contextPath}/receptionist/appointments?action=add"
           class="btn btn-primary btn-sm">+ New Appointment</a>
      </div>
    </header>

    <div class="page-body">
      <jsp:include page="/WEB-INF/jsp/toast.jsp"/>

      <div class="tbl-wrap">
        <c:choose>
          <c:when test="${empty appointments}">
            <div class="empty"><div class="ei">◷</div><p>No appointments found.</p></div>
          </c:when>
          <c:otherwise>
            <table>
              <thead><tr>
                <th>#</th>
                <th>Patient</th>
                <th>Doctor</th>
                <th>Specialization</th>
                <th>Date</th>
                <th>Time</th>
                <th>Status</th>
                <th>Actions</th>
              </tr></thead>
              <tbody>
                <c:forEach items="${appointments}" var="a" varStatus="s">
                  <tr>
                    <td style="color:var(--text-muted)">${s.index + 1}</td>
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
                    <td>
                      <div style="display:flex;gap:6px;">
                        <a href="${pageContext.request.contextPath}/receptionist/appointments?action=edit&id=${a.id}"
                           class="btn btn-ghost btn-sm">Edit</a>
                        <a href="${pageContext.request.contextPath}/receptionist/appointments?action=delete&id=${a.id}"
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Cancel this appointment?')">Delete</a>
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
