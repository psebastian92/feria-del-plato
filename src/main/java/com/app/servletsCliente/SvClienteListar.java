package com.app.servletsCliente;

import java.io.IOException;
import java.util.List;

import com.app.logica.Cliente;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvClienteListar", urlPatterns = {"/SvClienteListar"})
public class SvClienteListar extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    ControladoraLogica control = new ControladoraLogica();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 🔹 Obtener lista de clientes desde la lógica
        List<Cliente> listaClientes = control.listarClientes();

        // 🔹 Enviar lista al JSP
        request.setAttribute("listaClientes", listaClientes);

        // 🔹 Recuperar mensajes (opcional)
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

        // 🔹 Redirigir a la vista
        request.getRequestDispatcher("vistas/cliente-lista.jsp").forward(request, response);
    }
}
