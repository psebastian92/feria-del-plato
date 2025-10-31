<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Panel del Vendedor</title>

<!-- CSS externo -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos-vendedor.css">
</head>
<body>

    <main class="contenedor">
        <h1>👨‍🍳 Panel del Vendedor</h1>
        <h3>Seleccioná una opción para continuar</h3>

        <div class="opciones">
            <a class="btn-opcion" href="${pageContext.request.contextPath}/SvPedidoListar">
                📦 Pedidos pendientes
            </a>

            <a class="btn-opcion" href="${pageContext.request.contextPath}/SvProductoListar">
                📋 Ver listado de productos
            </a>

            <a class="btn-opcion" href="${pageContext.request.contextPath}/vistas/producto-crear.jsp">
                ➕ Agregar producto
            </a>
        </div>

        <footer>
            &copy; 2025 - Feria del Plato | Panel de Vendedor
        </footer>
    </main>

</body>
</html>
