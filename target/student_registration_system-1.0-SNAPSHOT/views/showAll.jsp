<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> <%@
taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> <%@ taglib
prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width,initial-scale=1" />
    <title>All Students</title>
    <link
      rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css"
    />
  </head>
  <body>
    <div class="container">
      <div class="header">
        <h2>Registered Students</h2>
        <div class="nav">
          <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
          <a href="${pageContext.request.contextPath}/register">Register</a>
        </div>
      </div>

      <div class="card">
        <c:if test="${not empty error}">
          <div class="error">${error}</div>
        </c:if>

        <div class="table-responsive">
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Year</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach items="${students}" var="s">
                <tr>
                  <td>${s.id}</td>
                  <td>${fn:escapeXml(s.name)}</td>
                  <td>${fn:escapeXml(s.email)}</td>
                  <td>${s.year}</td>
                </tr>
              </c:forEach>
              <c:if test="${empty students}">
                <tr>
                  <td colspan="4" class="small">No registered students yet.</td>
                </tr>
              </c:if>
            </tbody>
          </table>
        </div>
      </div>

      <div class="footer">
        Students list is responsive and shows latest entries first.
      </div>
    </div>
  </body>
</html>
