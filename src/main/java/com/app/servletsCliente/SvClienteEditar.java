package com.app.servletsCliente;

import java.io.IOException;

import com.app.logica.Cliente;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvClienteEditar", urlPatterns = { "/SvClienteEditar" })
public class SvClienteEditar extends HttpServlet {
    private static final long serialVersionUID = 1L;
    ControladoraLogica control = new ControladoraLogica();

    // 🔹 Mostrar formulario con los datos actuales del cliente
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Cliente cli = control.buscarUnCliente(id);

        if (cli != null) {
            request.setAttribute("cliente", cli);
            request.getRequestDispatcher("vistas/cliente-editar.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "No se encontró el cliente con ID " + id);
            request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
        }
    }

    // 🔹 Actualizar los datos del cliente
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1️⃣ Obtener parámetros del formulario
            int id = Integer.parseInt(request.getParameter("id"));
            String nombre = request.getParameter("nombre");
            String apellido = request.getParameter("apellido");
            int edad = Integer.parseInt(request.getParameter("edad"));
            String telefono = request.getParameter("telefono");
            String rol = request.getParameter("rol");
            String detalle = request.getParameter("detalle");

            // 2️⃣ Validaciones básicas
            if (nombre == null || nombre.isBlank() ||
                apellido == null || apellido.isBlank() ||
                rol == null || rol.isBlank()) {
                throw new Exception("Nombre, apellido y rol son obligatorios.");
            }

            // 3️⃣ Buscar y actualizar cliente existente
            Cliente cli = control.buscarUnCliente(id);
            if (cli == null) {
                throw new Exception("No existe un cliente con ID " + id);
            }

            cli.setNombre(nombre);
            cli.setApellido(apellido);
            cli.setEdad(edad);
            cli.setTelefono(telefono);
            cli.setRol(rol);
            cli.setDetalle(detalle);

            // 4️⃣ Guardar los cambios
            control.editarCliente(cli);

            // 5️⃣ Redirigir a la lista actualizada
            response.sendRedirect("SvClienteListar");

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
        }
    }
}
