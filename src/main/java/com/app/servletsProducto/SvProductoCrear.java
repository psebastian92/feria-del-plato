package com.app.servletsProducto;

import java.io.IOException;
import java.util.List;

import com.app.logica.Cliente;
import com.app.logica.Pedido;
import com.app.logica.Producto;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvProductoCrear", urlPatterns = {"/SvProductoCrear"})
public class SvProductoCrear extends HttpServlet {
    private static final long serialVersionUID = 1L;
    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        double precio = Double.parseDouble(request.getParameter("precio"));
        String tipo = request.getParameter("tipoProducto");

        try {
            Producto prod = new Producto(nombre, precio, tipo);
            control.crearProducto(prod);
            response.sendRedirect("SvProductoListar");
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
        }
    }
}


