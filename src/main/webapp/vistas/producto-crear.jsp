<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Agregar Producto</title>

<!-- CSS externo -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos-producto-crear.css">
</head>
<body>

    <h2>Agregar nuevo producto</h2>

    <%
        // Verificar si el servlet envió un mensaje de error o confirmación
        String error = (String) request.getAttribute("error");
        String exito = (String) request.getAttribute("exito");
    %>

    <% if (error != null) { %>
        <div class="alert alert-danger"><%= error %></div>
    <% } %>

    <% if (exito != null) { %>
        <div class="alert alert-success"><%= exito %></div>
    <% } %>

    <form action="${pageContext.request.contextPath}/SvProductoCrear" method="post">
        <!-- Nombre -->
        <label for="nombre">Nombre del producto:</label>
        <input type="text" id="nombre" name="nombre" required maxlength="100">

        <!-- Precio -->
        <label for="precio">Precio ($):</label>
        <input type="number" id="precio" name="precio" step="0.01" min="0" required>

        <!-- Categoría -->
        <label for="categoria">Categoría:</label>
        <input type="text" id="categoria" name="tipoProducto" maxlength="50" placeholder="Ej: Bebidas, Postres, Platos principales">

        <button type="submit">🍲 Crear Producto</button>
    </form>

    <div class="links">
        <a href="${pageContext.request.contextPath}/SvProductoListar">⬅ Volver al listado</a>
        <a href="${pageContext.request.contextPath}/index.jsp">🏠 Volver al inicio</a>
    </div>

</body>
</html>
