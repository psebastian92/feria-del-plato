<form action="SvPedidoEditar" method="post">
    <input type="hidden" name="id" value="${pedido.id}">

    <label>Cliente:</label>
    <select name="cliente" required>
        <c:forEach var="cli" items="${listaClientes}">
            <option value="${cli.id}" ${cli.id == pedido.cliente.id ? "selected" : ""}>
                ${cli.nombre} ${cli.apellido}
            </option>
        </c:forEach>
    </select>

    <label>Producto:</label>
    <select name="producto" required>
        <c:forEach var="prod" items="${listaProductos}">
            <option value="${prod.id}" ${prod.id == pedido.producto.id ? "selected" : ""}>
                ${prod.nombre} - $${prod.precio}
            </option>
        </c:forEach>
    </select>

    <label>Cantidad:</label>
    <input type="number" name="cantidad" value="${pedido.cantidad}" min="1" required>

    <label>Fecha:</label>
    <input type="date" name="fecha" value="${pedido.fecha}" required>

    <button type="submit">Guardar cambios</button>
</form>
