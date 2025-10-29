<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Lista de Clientes</title>
    <style>
        body { font-family: Arial; background: #f4f4f4; }
        h2 { text-align: center; }
        table { margin: 20px auto; border-collapse: collapse; width: 90%; background: #fff; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        th { background: #0077cc; color: white; }
        a.button {
            background: #0077cc; color: white; padding: 5px 10px;
            border-radius: 5px; text-decoration: none;
        }
        a.button:hover { background: #005fa3; }
        .top-links { text-align: center; margin: 15px; }
    </style>
</head>
<body>

<h2>Lista de Clientes</h2>

<div class="top-links">
    <a class="button" href="${pageContext.request.contextPath}/SvClienteCrear">➕ Agregar nuevo cliente</a>
    <a class="button" href="${pageContext.request.contextPath}/index.jsp">🏠 Volver al inicio</a>
</div>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Apellido</th>
            <th>Edad</th>
            <th>Teléfono</th>
            <th>Rol</th>
            <th>Detalle</th>
            <th>Acciones</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="cli" items="${listaClientes}">
            <tr>
                <td>${cli.id}</td>
                <td>${cli.nombre}</td>
                <td>${cli.apellido}</td>
                <td>${cli.edad}</td>
                <td>${cli.telefono}</td>
                <td>${cli.rol}</td>
                <td>${cli.detalle}</td>
                <td>
                    <a class="button" href="${pageContext.request.contextPath}/SvClienteEditar?id=${cli.id}">✏️ Editar</a>
                    <a class="button" href="${pageContext.request.contextPath}/SvClienteEliminar?id=${cli.id}" 
                       onclick="return confirm('¿Seguro que querés eliminar este cliente?');">🗑️ Eliminar</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>
