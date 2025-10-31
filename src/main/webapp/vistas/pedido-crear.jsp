<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.app.logica.Cliente"%>
<%@ page import="com.app.logica.Producto"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Crear Pedido</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos-pedido-crear.css">
</head>
<body>

    <h2>Crear nuevo pedido</h2>

    <%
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
        <div class="cliente-section">
            <select name="clienteId" id="cliente" required>
                <option value="">-- Seleccione un cliente --</option>
                <% if (listaClientes != null) {
                    for (Cliente cli : listaClientes) { %>
                        <option value="<%=cli.getId()%>"><%=cli.getNombre()%> <%=cli.getApellido()%></option>
                <% } } %>
            </select>
            <button type="button" class="add-btn"
                onclick="window.location.href='${pageContext.request.contextPath}/SvClienteCrear'">➕ Agregate</button>
        </div>

        <!-- Productos -->
        <div id="productos-container">
            <div class="producto-item">
                <label>Producto:</label>
                <select name="productoId" required>
                    <option value="">-- Seleccione un producto --</option>
                    <% if (listaProductos != null) {
                        for (Producto prod : listaProductos) { %>
                            <option value="<%=prod.getId()%>"><%=prod.getNombre()%> ($<%=prod.getPrecio()%>)</option>
                    <% } } %>
                </select>

                <label>Cantidad:</label>
                <input type="number" name="cantidad" min="1" required>

                <button type="button" class="btn-remover" aria-label="Quitar producto">✖</button>
            </div>
        </div>

        <button type="button" class="add-btn" id="addProducto">➕ Agregar otro producto</button>

        <!-- Fecha eliminada (la setea el servidor automáticamente) -->

        <button type="submit">📦 Enviar Pedido</button>
    </form>

    <div class="links">
        <a href="${pageContext.request.contextPath}/SvPedidoListar">⬅ Volver al listado</a>
        <a href="${pageContext.request.contextPath}/index.jsp">🏠 Volver al inicio</a>
    </div>

<script>
// Esperar a que cargue el DOM
document.addEventListener('DOMContentLoaded', () => {
  const contenedor = document.getElementById('productos-container');
  const btnAgregar = document.getElementById('addProducto');

  // Agregar una nueva fila de producto
  btnAgregar.addEventListener('click', () => {
    const fila = contenedor.firstElementChild.cloneNode(true);
    // Limpiar valores de la fila clonada
    fila.querySelectorAll('select, input').forEach(el => el.value = '');
    contenedor.appendChild(fila);
  });

  // Quitar una fila (delegación de eventos)
  contenedor.addEventListener('click', (e) => {
    if (e.target.classList.contains('btn-remover')) {
      // Evitar borrar la última fila
      if (contenedor.children.length > 1) {
        e.target.closest('.producto-item').remove();
      } else {
        // Si es la única, solo limpia
        const fila = e.target.closest('.producto-item');
        fila.querySelectorAll('select, input').forEach(el => el.value = '');
      }
    }
  });
});
</script>

</body>
</html>
