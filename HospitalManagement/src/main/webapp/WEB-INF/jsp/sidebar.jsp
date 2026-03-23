<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<aside class="sidebar">
  <div class="sidebar-brand">
    <div class="brand-icon">🏥</div>
    <div class="brand-name">Medi<span>Core</span></div>
  </div>

  <div class="sidebar-user">
    <div class="user-avatar">${user.fullName.substring(0,1).toUpperCase()}</div>
    <div class="user-info">
      <div class="user-name">${user.fullName}</div>
      <div class="user-role ${user.role eq 'ADMIN' ? 'admin' : ''}">${user.role}</div>
    </div>
  </div>

  <nav class="sidebar-nav">
    <div class="nav-label">Overview</div>
    <a href="${pageContext.request.contextPath}/dashboard"
       class="nav-link ${currentPage eq 'dashboard' ? 'active' : ''}">
      <span class="nav-icon">⬡</span> Dashboard
    </a>

    <c:if test="${user.role eq 'ADMIN'}">
      <div class="nav-label">Admin</div>
      <a href="${pageContext.request.contextPath}/admin/doctors"
         class="nav-link ${currentPage eq 'doctors' ? 'active' : ''}">
        <span class="nav-icon">⚕</span> Doctors
      </a>
      <a href="${pageContext.request.contextPath}/admin/patients"
         class="nav-link ${currentPage eq 'patients' ? 'active' : ''}">
        <span class="nav-icon">◎</span> Patients
      </a>
    </c:if>

    <c:if test="${user.role eq 'RECEPTIONIST' or user.role eq 'ADMIN'}">
      <div class="nav-label">Scheduling</div>
      <a href="${pageContext.request.contextPath}/receptionist/appointments"
         class="nav-link ${currentPage eq 'appointments' ? 'active' : ''}">
        <span class="nav-icon">◷</span> Appointments
      </a>
    </c:if>
  </nav>

  <div class="sidebar-footer">
    <a href="${pageContext.request.contextPath}/logout" class="logout-link">
      <span>↩</span> Sign Out
    </a>
  </div>
</aside>
