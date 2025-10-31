<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page import="com.app.logica.Pedido" %>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Comprobante de Pedido</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos-pedido-comprobante.css">
</head>
<body>

    <h2>📄 Comprobante de Pedido</h2>

    <%
        String mensaje = (String) request.getAttribute("mensaje");
        List<Pedido> pedidosCreados = (List<Pedido>) request.getAttribute("pedidosCreados");
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    %>

    <% if (mensaje != null) { %>
        <div class="alert alert-success"><%= mensaje %></div>
    <% } %>

    <div class="comprobante">
        <% if (pedidosCreados != null && !pedidosCreados.isEmpty()) { 
               Pedido primero = pedidosCreados.get(0);
        %>
            <p><strong>Cliente:</strong> <%= primero.getCliente().getNombre() %> <%= primero.getCliente().getApellido() %></p>
            <p><strong>Fecha y hora:</strong> <%= primero.getFechaHora().format(formato) %></p>

            <h3>Productos incluidos:</h3>
            <ul>
            <% 
                double totalGeneral = 0;
                for (Pedido ped : pedidosCreados) { 
                    totalGeneral += ped.calcularTotal();
            %>
                <li>
                    <%= ped.getProducto().getNombre() %> — 
                    Cantidad: <%= ped.getCantidad() %> — 
                    Subtotal: $<%= String.format("%.2f", ped.calcularTotal()) %>
                </li>
            <% } %>
            </ul>

            <p class="total"><strong>Total del pedido:</strong> $<%= String.format("%.2f", totalGeneral) %></p>

        <% } else { %>
            <p>No se encontraron datos del pedido.</p>
        <% } %>
    </div>

    <div class="acciones">
        <button onclick="window.print()">💾 Guardar o imprimir comprobante</button>
        <a href="${pageContext.request.contextPath}/SvPedidoListar">⬅ Volver al listado</a>
        <a href="${pageContext.request.contextPath}/index.jsp">🏠 Volver al inicio</a>
    </div>

</body>
</html>
