<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
    <style>
        body { font-family: Arial; background: #ffe6e6; color: #b30000; text-align: center; padding-top: 50px; }
        a { color: #0077cc; text-decoration: none; }
    </style>
</head>
<body>
    <h2>❌ Ocurrió un error</h2>
    <p>${error}</p>
    <a href="${pageContext.request.contextPath}/index.jsp">Volver al inicio</a>
</body>
</html>
