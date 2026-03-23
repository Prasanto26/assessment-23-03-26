<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:if test="${not empty param.msg}">
  <c:choose>
    <c:when test="${param.msg eq 'saved'}">
      <div class="toast">✓ &nbsp;Record saved successfully</div>
    </c:when>
    <c:when test="${param.msg eq 'deleted'}">
      <div class="toast error">✕ &nbsp;Record deleted</div>
    </c:when>
  </c:choose>
</c:if>
