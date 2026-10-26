<!DOCTYPE html>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%> <%@
taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html lang="en">
  <head>
    <meta charset="utf-8" />
    <meta name="viewport" content="width=device-width,initial-scale=1" />
    <link rel="icon" href="${pageContext.request.contextPath}/favicon.ico" />
    <title>Mewvies</title>
    <script
      type="module"
      crossorigin
      src="${pageContext.request.contextPath}/assets/${appJsFilename}"
    ></script>
    <link
      rel="stylesheet"
      crossorigin
      href="${pageContext.request.contextPath}/assets/${appCssFilename}"
    />
  </head>
  <body
    data-contextRoot="${pageContext.request.contextPath}/"
    data-apiRoot="${pageContext.request.contextPath}/api/"
  >
    <div id="app"></div>
  </body>
</html>
