<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.app.logica.Cliente" %>
<%@ page import="com.app.logica.Producto" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Crear Pedido</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8f9fa;
            margin: 40px;
        }
        h2 {
            color: #333;
            margin-bottom: 25px;
        }
        form {
            background-color: white;
            padding: 25px;
            border-radius: 6px;
            width: 450px;
            box-shadow: 0 0 8px rgba(0,0,0,0.1);
        }
        label {
            display: block;
            margin-top: 12px;
            font-weight: bold;
        }
        select, input[type="number"], input[type="date"] {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border-radius: 4px;
            border: 1px solid #ccc;
        }
        button {
            margin-top: 20px;
            background-color: #007bff;
            color: white;
            border: none;
            padding: 10px 15px;
            border-radius: 4px;
            cursor: pointer;
        }
        button:hover {
            background-color: #0056b3;
        }
        .alert {
            width: 90%;
            padding: 10px;
            border-radius: 4px;
            margin-bottom: 15px;
        }
        .alert-danger {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        a {
            text-decoration: none;
            color: #007bff;
            display: inline-block;
            margin-top: 15px;
        }
    </style>
</head>
<body>

    <h2>Registrar nuevo pedido</h2>

    <%
        // Recuperar listas enviadas desde el servlet
        List<Cliente> listaClientes = (List<Cliente>) request.getAttribute("listaClientes");
        List<Producto> listaProductos = (List<Producto>) request.getAttribute("listaProductos");
        String error = (String) request.getAttribute("error");
    %>

    <% if (error != null) { %>
        <div class="alert alert-danger"><%= error %></div>
    <% } %>

    <form action="SvPedidoCrear" method="post">

        <!-- Cliente -->
        <label for="cliente">Cliente:</label>
        <select name="clienteId" id="cliente" required>
            <option value="">-- Seleccione un cliente --</option>
            <% 
                if (listaClientes != null) {
                    for (Cliente cli : listaClientes) {
            %>
                        <option value="<%= cli.getId() %>">
                            <%= cli.getNombre() %> <%= cli.getApellido() %>
                        </option>
            <%
                    }
                }
            %>
        </select>

        <!-- Producto -->
        <label for="producto">Producto:</label>
        <select name="productoId" id="producto" required>
            <option value="">-- Seleccione un producto --</option>
            <% 
                if (listaProductos != null) {
                    for (Producto prod : listaProductos) {
            %>
                        <option value="<%= prod.getId() %>">
                            <%= prod.getNombre() %> ($<%= prod.getPrecio() %>)
                        </option>
            <%
                    }
                }
            %>
        </select>

        <!-- Cantidad -->
        <label for="cantidad">Cantidad:</label>
        <input type="number" id="cantidad" name="cantidad" min="1" required>

        <!-- Fecha -->
        <label for="fecha">Fecha:</label>
        <input type="date" id="fecha" name="fecha" required>

        <button type="submit">💾 Guardar Pedido</button>
    </form>

    <a href="${pageContext.request.contextPath}/SvPedidoListar">⬅ Volver al listado</a>

</body>
</html>
