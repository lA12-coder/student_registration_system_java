<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> <%@
taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html>
  <head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width,initial-scale=1" />
    <title>Registration Successful</title>
    <link
      rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css"
    />
    <meta
      http-equiv="refresh"
      content="4;url=${pageContext.request.contextPath}/show_all"
    />
  </head>
  <body>
    <div class="container">
      <div class="header">
        <h2>Success</h2>
        <div class="nav">
          <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
          <a href="${pageContext.request.contextPath}/show_all"
            >View Students</a
          >
        </div>
      </div>

      <div class="card">
        <div class="message">${message}</div>
        <p class="meta-redirect">
          You will be redirected to the students list in a few seconds. If not,
          <a href="${pageContext.request.contextPath}/show_all">click here</a>.
        </p>
      </div>

      <div class="footer">Thank you, ${fn:escapeXml(studentName)}! ✅</div>
    </div>
  </body>
</html>
