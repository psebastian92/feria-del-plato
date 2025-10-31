<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.app.logica.Cliente"%>
<!DOCTYPE html>
<html>
<head>
<title>Lista de Clientes</title>
<style>
body {
	font-family: Arial;
	background: #f4f4f4;
}

h2 {
	text-align: center;
}

table {
	margin: 20px auto;
	border-collapse: collapse;
	width: 90%;
	background: #fff;
}

th, td {
	border: 1px solid #ccc;
	padding: 8px;
	text-align: center;
}

th {
	background: #0077cc;
	color: white;
}

a.button {
	background: #0077cc;
	color: white;
	padding: 5px 10px;
	border-radius: 5px;
	text-decoration: none;
}

a.button:hover {
	background: #005fa3;
}

.top-links {
	text-align: center;
	margin: 15px;
}
</style>
</head>
<body>

	<h2>Lista de Clientes</h2>

	<div class="top-links">
		<a class="button" href="<%=request.getContextPath()%>/SvClienteCrear">➕
			Agregar nuevo cliente</a> <a class="button"
			href="<%=request.getContextPath()%>/index.jsp">🏠 Volver al
			inicio</a>
	</div>

	<%
	// Obtener la lista de clientes desde el request
	List<Cliente> listaClientes = (List<Cliente>) request.getAttribute("listaClientes");
	%>

	<table>
		<thead>
			<tr>
				<th>Nombre</th>
				<th>Apellido</th>
				<th>Teléfono</th>
				<th>Rol</th>
				<th>Detalle</th>
				<th>Acciones</th>
			</tr>
		</thead>
		<tbody>
			<%
			if (listaClientes != null && !listaClientes.isEmpty()) {
				for (Cliente cli : listaClientes) {
			%>
			<tr>
				<td><%=cli.getNombre()%></td>
				<td><%=cli.getApellido()%></td>
				<td><%=cli.getTelefono()%></td>
				<td><%=cli.getRol()%></td>
				<td><%=cli.getDetalle()%></td>
				<td><a class="button"
					href="<%=request.getContextPath()%>/SvClienteEditar?id=<%=cli.getId()%>">✏️
						Editar</a> <a class="button"
					href="<%=request.getContextPath()%>/SvClienteEliminar?id=<%=cli.getId()%>"
					onclick="return confirm('¿Seguro que querés eliminar este cliente?');">🗑️
						Eliminar</a></td>
			</tr>
			<%
			}
			} else {
			%>
			<tr>
				<td colspan="7">No hay clientes cargados.</td>
			</tr>
			<%
			}
			%>

		</tbody>
	</table>

</body>
</html>
