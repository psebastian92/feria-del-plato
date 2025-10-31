<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Feria del Plato - Inicio</title>
    <style>
        html, body {
            height: 100%;
            margin: 0;
            padding: 0;
        }
        body { 
            display: flex;
            flex-direction: column;
            justify-content: space-between;
            font-family: Arial, sans-serif; 
            background-color: #fafafa; 
            text-align: center; 
        }
        main {
            flex: 1;
            margin-top: 80px;
        }
        h1 { 
            color: #444; 
            font-size: 2.4em;
        }
        h3 { 
            color: #777; 
            margin-bottom: 40px;
        }
        .role-btn {
            display: inline-block;
            margin: 20px;
            padding: 20px 35px;
            background-color: #0077cc;
            color: white;
            text-decoration: none;
            border-radius: 12px;
            font-size: 1.3em;
            transition: background 0.3s ease;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }
        .role-btn:hover { background-color: #005fa3; }
        .menu-links {
            margin-top: 50px;
        }
        .menu-links a {
            display: inline-block;
            margin: 10px;
            padding: 12px 25px;
            background-color: #444;
            color: white;
            border-radius: 8px;
            text-decoration: none;
            font-size: 1em;
        }
        .menu-links a:hover { background-color: #222; }
        footer {
            background-color: #f0f0f0;
            padding: 15px 0;
            font-size: 0.9em;
            color: #777;
        }
    </style>
</head>
<body>
    <main>
        <h1>🍽 Feria del Plato</h1>
        <h3>Bienvenido/a — Elegí tu rol para comenzar</h3>

        <div>
            <a class="role-btn" href="<%= request.getContextPath() %>/SvPedidoCrear">🧍‍♂️ Soy Cliente</a>
            <a class="role-btn" href="<%= request.getContextPath() %>/vistas/vendedor.jsp">🧑‍🍳 Soy Vendedor</a>
        </div>
    </main>

    <footer>
        &copy; 2025 - Proyecto Escolar Feria del Plato
    </footer>
</body>
</html>
