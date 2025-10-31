package com.app.servletsProducto;

import java.io.IOException;
import java.util.List;

import com.app.logica.Producto;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvProductoListar", urlPatterns = {"/SvProductoListar"})
public class SvProductoListar extends HttpServlet {
    private static final long serialVersionUID = 1L;
    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener la lista de productos desde la lógica
        List<Producto> listaProductos = control.listarProductos();
        request.setAttribute("listaProductos", listaProductos);

        // Recuperar mensajes de sesión (éxito o error)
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

        // Redirigir a la vista JSP de listado
        request.getRequestDispatcher("vistas/producto-listar.jsp").forward(request, response);
    }
}
