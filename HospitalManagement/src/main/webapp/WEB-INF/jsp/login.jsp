<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>MediCore HMS — Sign In</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css"/>
</head>
<body>
<div class="login-orb login-orb-1"></div>
<div class="login-orb login-orb-2"></div>

<div class="login-page">
  <div class="login-card">
    <div class="login-logo">
      <div class="brand-icon">🏥</div>
      <div class="brand-name">Medi<span>Core</span></div>
    </div>

    <div class="login-h">Welcome back</div>
    <div class="login-sub">Sign in to your HMS workspace</div>

    <c:if test="${not empty error}">
      <div class="login-error">⚠ ${error}</div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/login" class="login-form">
      <div class="form-group">
        <label class="form-label">Username</label>
        <input type="text" name="username" class="form-control"
               placeholder="your username" autocomplete="username" required/>
      </div>
      <div class="form-group">
        <label class="form-label">Password</label>
        <input type="password" name="password" class="form-control"
               placeholder="••••••••" autocomplete="current-password" required/>
      </div>
      <button type="submit" class="login-btn">Sign In →</button>
    </form>

    <div class="creds-hint">
      <div class="cred-row">
        <span>Admin</span>
        <span><code>admin</code> / <code>admin123</code></span>
      </div>
      <div class="cred-row">
        <span>Receptionist</span>
        <span><code>receptionist</code> / <code>recep123</code></span>
      </div>
    </div>
  </div>
</div>
</body>
</html>
