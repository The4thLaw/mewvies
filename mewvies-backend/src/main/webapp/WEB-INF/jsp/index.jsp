<!DOCTYPE html>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%> <%@
taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html lang="en">
  <head>
    <meta charset="utf-8" />
    <link rel="icon" href="${pageContext.request.contextPath}/favicon.ico" />
    <link
      rel="mask-icon"
      href="${pageContext.request.contextPath}/icon-mask.svg"
      color="#8237cd"
    />
    <meta
      name="viewport"
      content="width=device-width, initial-scale=1.0, viewport-fit=cover"
    />
    <meta name="mobile-web-app-capable" content="yes" />
    <meta name="apple-mobile-web-app-capable" content="yes" />
    <meta
      name="theme-color"
      content="#dddddd"
      media="(prefers-color-scheme: light)"
    />
    <meta
      name="theme-color"
      content="#333333"
      media="(prefers-color-scheme: dark)"
    />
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
    <link
      rel="manifest"
      href="${pageContext.request.contextPath}/manifest.webmanifest"
    />
    <script
      id="vite-plugin-pwa:register-sw"
      src="${pageContext.request.contextPath}/registerSW.js"
    ></script>
  </head>
  <body
    data-contextRoot="${pageContext.request.contextPath}/"
    data-apiRoot="${pageContext.request.contextPath}/api/"
  >
    <div id="app"></div>
  </body>
</html>
