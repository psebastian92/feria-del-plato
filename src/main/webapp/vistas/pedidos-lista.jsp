<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="java.time.format.DateTimeFormatter"%>
<%@ page import="com.app.logica.Pedido"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Listado de Pedidos</title>

<!-- CSS externo -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos-pedido-listar.css">
</head>
<body>

	<h2>📋 Listado de Pedidos</h2>

	<%
	// Recuperar datos pasados desde el servlet
	String mensaje = (String) request.getAttribute("mensaje");
	String error = (String) request.getAttribute("error");
	List<Pedido> listaPedidos = (List<Pedido>) request.getAttribute("listaPedidos");
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	%>

	<% if (mensaje != null) { %>
		<div class="alert alert-success"><%= mensaje %></div>
	<% } %>

	<% if (error != null) { %>
		<div class="alert alert-danger"><%= error %></div>
	<% } %>

	<div class="tabla-contenedor">
	<table>
		<thead>
			<tr>
				<th>ID</th>
				<th>Cliente</th>
				<th>Producto</th>
				<th>Cantidad</th>
				<th>Fecha</th>
				<th>Total ($)</th>
				<th>Acciones</th>
			</tr>
		</thead>
		<tbody>
			<%
			if (listaPedidos != null && !listaPedidos.isEmpty()) {
				for (Pedido ped : listaPedidos) {
					double total = ped.getCantidad() * ped.getProducto().getPrecio();
			%>
			<tr>
				<td><%= ped.getId() %></td>
				<td><%= ped.getCliente().getNombre() %> <%= ped.getCliente().getApellido() %></td>
				<td><%= ped.getProducto().getNombre() %></td>
				<td><%= ped.getCantidad() %></td>
				<td><%=ped.getFechaHora().format(formato)%></td>
				<td>$<%= String.format("%.2f", total) %></td>
				<td>
					<a href="${pageContext.request.contextPath}/SvPedidoEditar?id=<%= ped.getId() %>" class="btn-editar">✏️ Editar</a>
					<a href="${pageContext.request.contextPath}/SvPedidoEliminar?id=<%= ped.getId() %>" class="btn-eliminar"
					   onclick="return confirm('¿Seguro que desea eliminar este pedido?');">🗑️ Eliminar</a>
				</td>
			</tr>
			<%
				}
			} else {
			%>
			<tr>
				<td colspan="7">No hay pedidos registrados.</td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
	</div>

	<div class="links">
		<a href="${pageContext.request.contextPath}/SvPedidoCrear" class="btn-nuevo">➕ Crear nuevo pedido</a>
		<a href="${pageContext.request.contextPath}/index.jsp" class="btn-inicio">🏠 Volver al inicio</a>
	</div>

</body>
</html>
