<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!doctype html>
<html>
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width,initial-scale=1">
  <title>Register Student</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
  <div class="header">
    <h2>Student Registration</h2>
    <div class="nav">
      <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
      <a href="${pageContext.request.contextPath}/show_all">View Students</a>
    </div>
  </div>

  <div class="card">
    <c:if test="${not empty errors['general']}">
      <div class="error">${errors['general']}</div>
    </c:if>

    <form id="regForm" method="post" action="${pageContext.request.contextPath}/register" novalidate>

      <div class="form-row">
        <label for="name">Name</label>
        <input id="name" name="name" type="text" value="${fn:escapeXml(name)}" required>
        <c:if test="${not empty errors['name']}">
          <div class="field-error">${errors['name']}</div>
        </c:if>
      </div>

      <div class="form-row">
        <label for="email">Email</label>
        <input id="email" name="email" type="email" value="${fn:escapeXml(email)}" required>
        <c:if test="${not empty errors['email']}">
          <div class="field-error">${errors['email']}</div>
        </c:if>
      </div>

      <div class="form-row">
        <label for="year">Year</label>
        <select id="year" name="year" required>
          <option value="">-- Select Year --</option>
          <option value="1" ${year == '1' ? 'selected' : ''}>1</option>
          <option value="2" ${year == '2' ? 'selected' : ''}>2</option>
          <option value="3" ${year == '3' ? 'selected' : ''}>3</option>
          <option value="4" ${year == '4' ? 'selected' : ''}>4</option>
        </select>
        <c:if test="${not empty errors['year']}">
          <div class="field-error">${errors['year']}</div>
        </c:if>
      </div>

      <div class="form-row">
        <input type="submit" value="Register">
      </div>
    </form>
  </div>

  <div class="footer">
    <p class="small">Fields marked are required. Client and server-side validation applied.</p>
  </div>
</div>

<script src="${pageContext.request.contextPath}/js/validation.js"></script>
</body>
</html>