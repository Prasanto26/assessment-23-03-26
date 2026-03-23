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
  <title>MediCore — ${empty appointment ? 'New' : 'Edit'} Appointment</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>
<div class="app-layout">
  <jsp:include page="/WEB-INF/jsp/sidebar.jsp"/>
  <div class="main-content">
    <header class="topbar">
      <div class="topbar-left">
        <span class="topbar-title">${empty appointment ? 'New Appointment' : 'Edit Appointment'}</span>
        <span class="topbar-tag">Form</span>
      </div>
      <div class="topbar-right">
        <a href="${pageContext.request.contextPath}/receptionist/appointments" class="btn btn-ghost btn-sm">← Back</a>
      </div>
    </header>

    <div class="page-body">
      <div class="form-card">
        <form method="post" action="${pageContext.request.contextPath}/receptionist/appointments">
          <c:if test="${not empty appointment}">
            <input type="hidden" name="id" value="${appointment.id}"/>
          </c:if>

          <div class="form-grid">
            <div class="form-group">
              <label class="form-label">Patient</label>
              <select name="patientId" class="form-control" required>
                <option value="">Select patient</option>
                <c:forEach items="${patients}" var="p">
                  <option value="${p.id}" ${appointment.patientId eq p.id ? 'selected' : ''}>${p.name}</option>
                </c:forEach>
              </select>
            </div>

            <div class="form-group">
              <label class="form-label">Doctor</label>
              <select name="doctorId" class="form-control" required>
                <option value="">Select doctor</option>
                <c:forEach items="${doctors}" var="d">
                  <option value="${d.id}" ${appointment.doctorId eq d.id ? 'selected' : ''}>
                    ${d.name} — ${d.specialization}
                  </option>
                </c:forEach>
              </select>
            </div>

            <div class="form-group">
              <label class="form-label">Appointment Date</label>
              <input type="date" name="appointmentDate" class="form-control"
                     value="${appointment.appointmentDate}" required/>
            </div>

            <div class="form-group">
              <label class="form-label">Appointment Time</label>
              <input type="time" name="appointmentTime" class="form-control"
                     value="${appointment.appointmentTime}" required/>
            </div>

            <div class="form-group full">
              <label class="form-label">Status</label>
              <select name="status" class="form-control">
                <option value="Scheduled" ${appointment.status eq 'Scheduled' || empty appointment ? 'selected' : ''}>Scheduled</option>
                <option value="Completed" ${appointment.status eq 'Completed' ? 'selected' : ''}>Completed</option>
                <option value="Cancelled" ${appointment.status eq 'Cancelled' ? 'selected' : ''}>Cancelled</option>
              </select>
            </div>

            <div class="form-group full">
              <label class="form-label">Notes</label>
              <textarea name="notes" class="form-control"
                        placeholder="Any additional notes...">${appointment.notes}</textarea>
            </div>
          </div>

          <div class="form-actions">
            <button type="submit" class="btn btn-primary">
              ${empty appointment ? '+ Book Appointment' : '✓ Update Appointment'}
            </button>
            <a href="${pageContext.request.contextPath}/receptionist/appointments" class="btn btn-ghost">Cancel</a>
          </div>
        </form>
      </div>
    </div>
  </div>
</div>
</body>
</html>
