package com.app.servletsPedido;

import java.io.IOException;
import java.util.List;
import com.app.logica.Pedido;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvPedidoListar", urlPatterns = {"/SvPedidoListar"})
public class SvPedidoListar extends HttpServlet {
    private static final long serialVersionUID = 1L;
    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 🔹 Obtener lista de pedidos
            List<Pedido> listaPedidos = control.listarPedidos();

            // 🔹 Pasar lista al JSP
            request.setAttribute("listaPedidos", listaPedidos);

            // 🔹 Recuperar mensajes de sesión
            String mensaje = (String) request.getSession().getAttribute("mensaje");
            String error = (String) request.getSession().getAttribute("error");

            if (mensaje != null) {
                request.setAttribute("mensaje", mensaje);
                request.getSession().removeAttribute("mensaje");
            }
            if (error != null) {
                request.setAttribute("error", error);
                request.getSession().removeAttribute("error");
            }

            // 🔹 Redirigir a la vista JSP
            request.getRequestDispatcher("vistas/pedidos-lista.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("error", "Error al listar pedidos: " + e.getMessage());
            request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
        }
    }
}
