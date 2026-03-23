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
  <title>MediCore — ${empty patient ? 'Add' : 'Edit'} Patient</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>
<div class="app-layout">
  <jsp:include page="/WEB-INF/jsp/sidebar.jsp"/>
  <div class="main-content">
    <header class="topbar">
      <div class="topbar-left">
        <span class="topbar-title">${empty patient ? 'Add Patient' : 'Edit Patient'}</span>
        <span class="topbar-tag">Form</span>
      </div>
      <div class="topbar-right">
        <a href="${pageContext.request.contextPath}/admin/patients" class="btn btn-ghost btn-sm">← Back</a>
      </div>
    </header>

    <div class="page-body">
      <div class="form-card">
        <form method="post" action="${pageContext.request.contextPath}/admin/patients">
          <c:if test="${not empty patient}">
            <input type="hidden" name="id" value="${patient.id}"/>
          </c:if>

          <div class="form-grid">
            <div class="form-group full">
              <label class="form-label">Full Name</label>
              <input type="text" name="name" class="form-control"
                     placeholder="Patient full name" value="${patient.name}" required/>
            </div>

            <div class="form-group">
              <label class="form-label">Age</label>
              <input type="number" name="age" class="form-control"
                     placeholder="Age" min="0" max="120" value="${patient.age}" required/>
            </div>

            <div class="form-group">
              <label class="form-label">Gender</label>
              <select name="gender" class="form-control" required>
                <option value="">Select gender</option>
                <option value="Male"   ${patient.gender eq 'Male'   ? 'selected' : ''}>Male</option>
                <option value="Female" ${patient.gender eq 'Female' ? 'selected' : ''}>Female</option>
                <option value="Other"  ${patient.gender eq 'Other'  ? 'selected' : ''}>Other</option>
              </select>
            </div>

            <div class="form-group">
              <label class="form-label">Phone</label>
              <input type="text" name="phone" class="form-control"
                     placeholder="+91 98765 43210" value="${patient.phone}"/>
            </div>

            <div class="form-group">
              <label class="form-label">Blood Group</label>
              <select name="bloodGroup" class="form-control">
                <option value="">Select blood group</option>
                <c:forEach items="A+,A-,B+,B-,O+,O-,AB+,AB-" var="bg" delims=",">
                  <option value="${bg}" ${patient.bloodGroup eq bg ? 'selected' : ''}>${bg}</option>
                </c:forEach>
              </select>
            </div>

            <div class="form-group full">
              <label class="form-label">Email</label>
              <input type="email" name="email" class="form-control"
                     placeholder="patient@email.com" value="${patient.email}"/>
            </div>

            <div class="form-group full">
              <label class="form-label">Address</label>
              <textarea name="address" class="form-control"
                        placeholder="Full address...">${patient.address}</textarea>
            </div>
          </div>

          <div class="form-actions">
            <button type="submit" class="btn btn-primary">
              ${empty patient ? '+ Add Patient' : '✓ Update Patient'}
            </button>
            <a href="${pageContext.request.contextPath}/admin/patients" class="btn btn-ghost">Cancel</a>
          </div>
        </form>
      </div>
    </div>
  </div>
</div>
</body>
</html>
