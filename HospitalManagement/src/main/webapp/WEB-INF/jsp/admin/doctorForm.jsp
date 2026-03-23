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
  <title>MediCore — ${empty doctor ? 'Add' : 'Edit'} Doctor</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>
<div class="app-layout">
  <jsp:include page="/WEB-INF/jsp/sidebar.jsp"/>
  <div class="main-content">
    <header class="topbar">
      <div class="topbar-left">
        <span class="topbar-title">${empty doctor ? 'Add Doctor' : 'Edit Doctor'}</span>
        <span class="topbar-tag violet">Form</span>
      </div>
      <div class="topbar-right">
        <a href="${pageContext.request.contextPath}/admin/doctors" class="btn btn-ghost btn-sm">← Back</a>
      </div>
    </header>

    <div class="page-body">
      <div class="form-card">
        <form method="post" action="${pageContext.request.contextPath}/admin/doctors">
          <c:if test="${not empty doctor}">
            <input type="hidden" name="id" value="${doctor.id}"/>
          </c:if>

          <div class="form-grid">
            <div class="form-group full">
              <label class="form-label">Full Name</label>
              <input type="text" name="name" class="form-control"
                     placeholder="Dr. Full Name" value="${doctor.name}" required/>
            </div>

            <div class="form-group">
              <label class="form-label">Specialization</label>
              <select name="specialization" class="form-control" required>
                <option value="">Select specialization</option>
                <c:set var="specs" value="Cardiology,Neurology,Orthopedics,Pediatrics,Dermatology,Oncology,Radiology,Psychiatry,General Medicine,ENT,Ophthalmology,Gynecology"/>
                <c:forTokens items="${specs}" delims="," var="sp">
                  <option value="${sp}" ${doctor.specialization eq sp ? 'selected' : ''}>${sp}</option>
                </c:forTokens>
              </select>
            </div>

            <div class="form-group">
              <label class="form-label">Experience (Years)</label>
              <input type="number" name="experienceYears" class="form-control"
                     placeholder="0" min="0" max="60" value="${doctor.experienceYears}"/>
            </div>

            <div class="form-group">
              <label class="form-label">Phone</label>
              <input type="text" name="phone" class="form-control"
                     placeholder="+91 98765 43210" value="${doctor.phone}"/>
            </div>

            <div class="form-group">
              <label class="form-label">Email</label>
              <input type="email" name="email" class="form-control"
                     placeholder="doctor@hospital.com" value="${doctor.email}"/>
            </div>

            <div class="form-group full">
              <div class="form-check">
                <input type="checkbox" name="available" id="available"
                       ${empty doctor || doctor.available ? 'checked' : ''}/>
                <label for="available">Currently Available for Appointments</label>
              </div>
            </div>
          </div>

          <div class="form-actions">
            <button type="submit" class="btn btn-primary">
              ${empty doctor ? '+ Add Doctor' : '✓ Update Doctor'}
            </button>
            <a href="${pageContext.request.contextPath}/admin/doctors" class="btn btn-ghost">Cancel</a>
          </div>
        </form>
      </div>
    </div>
  </div>
</div>
</body>
</html>
