<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Feria del Plato - Inicio</title>
    <style>
        body { 
            font-family: Arial, sans-serif; 
            background-color: #fafafa; 
            text-align: center; 
        }
        h1 { color: #444; }
        a {
            display: inline-block;
            margin: 15px;
            padding: 10px 20px;
            background-color: #0077cc;
            color: white;
            text-decoration: none;
            border-radius: 8px;
        }
        a:hover { background-color: #005fa3; }
    </style>
</head>
<body>
    <h1>🍽 Feria del Plato</h1>
    <h3>Gestión de clientes, pedidos y productos</h3>

    <div>
        <a href="${pageContext.request.contextPath}/SvClienteListar">👥 Clientes</a>
        <a href="${pageContext.request.contextPath}/SvProductoListar">🥧 Productos</a>
        <a href="${pageContext.request.contextPath}/SvPedidoListar">🧾 Pedidos</a>
    </div>
</body>
</html>
