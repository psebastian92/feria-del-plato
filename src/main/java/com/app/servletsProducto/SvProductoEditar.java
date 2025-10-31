package com.app.servletsProducto;

import java.io.IOException;
import com.app.logica.Producto;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvProductoEditar", urlPatterns = {"/SvProductoEditar"})
public class SvProductoEditar extends HttpServlet {
    private static final long serialVersionUID = 1L;
    ControladoraLogica control = new ControladoraLogica();

    // 🔹 Muestra los datos actuales del producto en un formulario de edición
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Producto prod = control.buscarUnProducto(id);

        if (prod != null) {
            request.setAttribute("producto", prod);
            request.getRequestDispatcher("vistas/producto-editar.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "No se encontró el producto con ID " + id);
            request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
        }
    }

    // 🔹 Procesa los cambios del formulario
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String nombre = request.getParameter("nombre");
            double precio = Double.parseDouble(request.getParameter("precio"));
            String tipo = request.getParameter("tipoProducto");

            // Buscar el producto existente
            Producto prod = control.buscarUnProducto(id);
            if (prod == null) {
                throw new Exception("No existe un producto con ID " + id);
            }

            // Actualizar sus datos
            prod.setNombre(nombre);
            prod.setPrecio(precio);
            prod.setTipo(tipo);

            // Guardar cambios
            control.editarProducto(prod);

            // Redirigir al listado
            response.sendRedirect(request.getContextPath() + "/SvProductoListar");

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
        }
    }
}
