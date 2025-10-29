<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.app.logica.Pedido" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de Pedidos</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background-color: #f8f9fa;
        }
        h2 {
            color: #333;
            margin-bottom: 20px;
        }
        table {
            width: 90%;
            border-collapse: collapse;
            margin-bottom: 20px;
            background: white;
            box-shadow: 0 0 8px rgba(0,0,0,0.1);
        }
        th, td {
            border: 1px solid #ccc;
            padding: 10px 12px;
            text-align: center;
        }
        th {
            background-color: #007bff;
            color: white;
        }
        tr:nth-child(even) {
            background-color: #f2f2f2;
        }
        .alert {
            width: 90%;
            padding: 10px;
            border-radius: 4px;
            margin-bottom: 15px;
        }
        .alert-success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        .alert-danger {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        a {
            text-decoration: none;
            color: #007bff;
        }
        a:hover {
            text-decoration: underline;
        }
        .btn-nuevo {
            display: inline-block;
            background-color: #28a745;
            color: white;
            padding: 10px 15px;
            border-radius: 4px;
            text-decoration: none;
        }
        .btn-nuevo:hover {
            background-color: #218838;
        }
    </style>
</head>
<body>

    <h2>Listado de Pedidos</h2>

    <%
        // Recuperar datos pasados desde el servlet
        String mensaje = (String) request.getAttribute("mensaje");
        String error = (String) request.getAttribute("error");
        List<Pedido> listaPedidos = (List<Pedido>) request.getAttribute("listaPedidos");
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
                            <td><%= ped.getFecha() %></td>
                            <td>$<%= String.format("%.2f", total) %></td>
                            <td>
                                <a href="${pageContext.request.contextPath}/SvPedidoEditar?id=<%= ped.getId() %>">✏️ Editar</a> |
                                <a href="${pageContext.request.contextPath}/SvPedidoEliminar?id=<%= ped.getId() %>"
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

    <a href="${pageContext.request.contextPath}/SvPedidoCrear" class="btn-nuevo">➕ Crear nuevo pedido</a>

</body>
</html>
