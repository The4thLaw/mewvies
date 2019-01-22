<!DOCTYPE html>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html lang="en">
    <head>
    <meta charset="utf-8">
    <meta http-equiv=X-UA-Compatible content="IE=edge">
    <meta name=viewport content="width=device-width,initial-scale=1">
    <link rel=icon href=/favicon.ico>
    <title>Movies</title>
    <link href="/css/${appCssFilename}" rel="preload" as="style">
    <link href="/js/${appJsFilename}" rel="modulepreload" as="script">
    <link href="/js/${vendorJsFilename}" rel="modulepreload" as="script">
    <link href="/css/${appCssFilename}" rel="stylesheet">
</head>
<body data-apiRoot="${pageContext.request.contextPath}/api/">
    <noscript>
        <strong>We're sorry but this page doesn't work properly without JavaScript enabled. Please enable it to continue.</strong>
    </noscript>
    <div id=app></div>
    <script type="module" src="/js/${vendorJsFilename}"></script>
    <script type="module" src="/js/${appJsFilename}"></script>
    <script>
    !function(){var e=document,t=e.createElement("script");if(!("noModule"in t)&&"onbeforeload"in t){var n=!1;e.addEventListener("beforeload",function(e){if(e.target===t)n=!0;else if(!e.target.hasAttribute("nomodule")||!n)return;e.preventDefault()},!0),t.type="module",t.src=".",e.head.appendChild(t),t.remove()}}();
    </script>
    <script src="/js/${vendorLegacyJsFilename}" nomodule></script>
    <script src="/js/${appLegacyJsFilename}" nomodule></script>
</body>
</html>