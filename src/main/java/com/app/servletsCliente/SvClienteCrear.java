package com.app.servletsCliente;

import java.io.IOException;
import com.app.logica.Cliente;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvClienteCrear", urlPatterns = {"/SvClienteCrear"})
public class SvClienteCrear extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    ControladoraLogica control = new ControladoraLogica();

    // 🔹 Mostrar formulario para crear cliente
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("vistas/crearCliente.jsp").forward(request, response);
    }

    // 🔹 Crear un nuevo cliente
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        int edad = Integer.parseInt(request.getParameter("edad"));
        String telefono = request.getParameter("telefono");
        String rol = request.getParameter("rol");         // Ej: Alumno / Profesor / Padre
        String detalle = request.getParameter("detalle"); // Ej: 5°B / Matemática

        Cliente cli = new Cliente();
        cli.setNombre(nombre);
        cli.setApellido(apellido);
        cli.setEdad(edad);
        cli.setTelefono(telefono);
        cli.setRol(rol);
        cli.setDetalle(detalle);

        try {
            control.crearCliente(cli);
            response.sendRedirect("SvClienteListar"); // redirige al listado de clientes
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
        }
    }
}
