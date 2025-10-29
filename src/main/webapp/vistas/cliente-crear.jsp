<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Nuevo Cliente</title>
    <style>
        body { font-family: Arial; background: #fafafa; text-align: center; }
        form { display: inline-block; margin-top: 30px; text-align: left; }
        label { display: block; margin: 10px 0 5px; }
        input, select { width: 250px; padding: 8px; }
        button { margin-top: 15px; background: #0077cc; color: white; padding: 8px 15px; border: none; border-radius: 6px; }
        button:hover { background: #005fa3; }
        a { color: #0077cc; text-decoration: none; }
    </style>
</head>
<body>

<h2>Registrar nuevo cliente</h2>

<form action="${pageContext.request.contextPath}/SvClienteCrear" method="post">
    <label>Nombre:</label>
    <input type="text" name="nombre" required>

    <label>Apellido:</label>
    <input type="text" name="apellido" required>
    
    <label>Teléfono:</label>
    <input type="text" name="telefono">

    <label>Rol:</label>
    <select name="rol" required>
        <option value="">Seleccione...</option>
        <option value="Alumno">Alumno</option>
        <option value="Profesor">Profesor</option>
        <option value="Invitado">Invitado</option>
    </select>

    <label>Detalle (curso alumno / área docente):</label>
    <input type="text" name="detalle">

    <button type="submit">Guardar</button>
</form>

<br>
<a href="${pageContext.request.contextPath}/SvClienteListar">← Volver a la lista</a>

</body>
</html>
