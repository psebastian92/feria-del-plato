<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.app.logica.Producto"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Listado de Productos</title>

<!-- CSS externo -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos-producto-listar.css">
</head>
<body>

    <h2>📋 Listado de Productos</h2>

    <%
        // Recuperar la lista de productos desde el servlet
        List<Producto> listaProductos = (List<Producto>) request.getAttribute("listaProductos");
        String mensaje = (String) request.getAttribute("mensaje");
        String error = (String) request.getAttribute("error");
    %>

    <% if (mensaje != null) { %>
        <div class="alert alert-success"><%= mensaje %></div>
    <% } %>

    <% if (error != null) { %>
        <div class="alert alert-danger"><%= error %></div>
    <% } %>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Descripción</th>
                <th>Precio ($)</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
            <% if (listaProductos != null && !listaProductos.isEmpty()) { 
                for (Producto prod : listaProductos) { %>
                    <tr>
                        <td><%= prod.getId() %></td>
                        <td><%= prod.getNombre() %></td>
                        <td><%= prod.getTipo() %></td>
                        <td><%= prod.getPrecio() %></td>
                        <td class="acciones">
                            <a href="${pageContext.request.contextPath}/SvProductoEditar?id=<%=prod.getId()%>" class="btn-editar">✏️ Editar</a>
                            <a href="${pageContext.request.contextPath}/SvProductoEliminar?id=<%=prod.getId()%>" class="btn-eliminar" onclick="return confirm('¿Seguro que querés eliminar este producto?');">🗑️ Eliminar</a>
                        </td>
                    </tr>
            <% } } else { %>
                    <tr>
                        <td colspan="5">No hay productos cargados.</td>
                    </tr>
            <% } %>
        </tbody>
    </table>

    <div class="links">
        <a href="${pageContext.request.contextPath}/vistas/producto-crear.jsp" class="btn-agregar">➕ Agregar nuevo producto</a>
        <a href="${pageContext.request.contextPath}/index.jsp">🏠 Volver al inicio</a>
        <a href="${pageContext.request.contextPath}/SvProductoListar">⬅ Volver al listado</a>
    </div>

</body>
</html>
