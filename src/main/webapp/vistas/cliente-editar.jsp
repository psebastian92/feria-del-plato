<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Editar Cliente</title>
    <style>
        body { font-family: Arial; background: #fafafa; text-align: center; }
        form { display: inline-block; margin-top: 30px; text-align: left; }
        label { display: block; margin: 10px 0 5px; }
        input, select { width: 250px; padding: 8px; }
        button { margin-top: 15px; background: #28a745; color: white; padding: 8px 15px; border: none; border-radius: 6px; }
        button:hover { background: #1f7e34; }
        a { color: #0077cc; text-decoration: none; }
    </style>
</head>
<body>

<h2>Editar Cliente</h2>

<form action="${pageContext.request.contextPath}/SvClienteEditar" method="post">
    <input type="hidden" name="id" value="${cliente.id}" />

    <label>Nombre:</label>
    <input type="text" name="nombre" value="${cliente.nombre}" required>

    <label>Apellido:</label>
    <input type="text" name="apellido" value="${cliente.apellido}" required>

    <label>Edad:</label>
    <input type="number" name="edad" value="${cliente.edad}" min="10" max="100" required>

    <label>Teléfono:</label>
    <input type="text" name="telefono" value="${cliente.telefono}">

    <label>Rol:</label>
    <select name="rol" required>
        <option value="Alumno" ${cliente.rol == 'Alumno' ? 'selected' : ''}>Alumno</option>
        <option value="Profesor" ${cliente.rol == 'Profesor' ? 'selected' : ''}>Profesor</option>
        <option value="Padre" ${cliente.rol == 'Padre' ? 'selected' : ''}>Padre</option>
        <option value="Invitado" ${cliente.rol == 'Invitado' ? 'selected' : ''}>Invitado</option>
    </select>

    <label>Detalle (curso o materia):</label>
    <input type="text" name="detalle" value="${cliente.detalle}">

    <button type="submit">Guardar cambios</button>
</form>

<br>
<a href="${pageContext.request.contextPath}/SvClienteListar">← Volver a la lista</a>

</body>
</html>
