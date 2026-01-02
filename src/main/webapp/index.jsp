<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width,initial-scale=1" />
    <title>Student Registration System</title>
    <link
      rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css"
    />
  </head>
  <body>
    <div class="container">
      <div class="header">
        <h1>Student Registration System</h1>
        <div class="nav">
          <a href="${pageContext.request.contextPath}/register"
            >Register Student</a
          >
          <a href="${pageContext.request.contextPath}/show_all"
            >View Students</a
          >
        </div>
      </div>

      <div class="card">
        <p>
          Welcome to the Student Registration System. Use the links above to
          register a new student or view all registered students.
        </p>
        <ul>
          <li><strong>Form validation:</strong> Client + server side</li>
          <li>
            <strong>Security:</strong> Prepared statements, input sanitization
          </li>
        </ul>
      </div>

      <div class="footer">
        Built with Java Servlet, JSP, MySQL, HTML, CSS, and JS.
      </div>
    </div>
  </body>
</html>
