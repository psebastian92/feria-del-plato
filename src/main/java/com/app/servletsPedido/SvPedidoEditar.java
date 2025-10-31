package com.app.servletsPedido;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.app.logica.Cliente;
import com.app.logica.Producto;
import com.app.logica.Pedido;
import com.app.logica.ControladoraLogica;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvPedidoEditar", urlPatterns = {"/SvPedidoEditar"})
public class SvPedidoEditar extends HttpServlet {
    private static final long serialVersionUID = 1L;
    ControladoraLogica control = new ControladoraLogica();

    // =========================================================
    // 🔹 GET: Mostrar formulario de edición del pedido
    // =========================================================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Pedido pedido = control.buscarUnPedido(id);

            if (pedido == null) {
                throw new Exception("No se encontró el pedido con ID " + id);
            }

            // Listas de clientes y productos para los combos
            List<Cliente> listaClientes = control.listarClientes();
            List<Producto> listaProductos = control.listarProductos();

            // Pasar datos al JSP
            request.setAttribute("pedido", pedido);
            request.setAttribute("listaClientes", listaClientes);
            request.setAttribute("listaProductos", listaProductos);

            // Mostrar el formulario de edición
            request.getRequestDispatcher("vistas/editarPedido.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
        }
    }

    // =========================================================
    // 🔹 POST: Actualizar pedido en la base
    // =========================================================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1️⃣ Obtener parámetros del formulario
            int id = Integer.parseInt(request.getParameter("id"));
            int idCliente = Integer.parseInt(request.getParameter("cliente"));
            int idProducto = Integer.parseInt(request.getParameter("producto"));
            int cantidad = Integer.parseInt(request.getParameter("cantidad"));
            String fechaStr = request.getParameter("fecha");

            // 2️⃣ Buscar entidades asociadas
            Pedido pedido = control.buscarUnPedido(id);
            Cliente cliente = control.buscarUnCliente(idCliente);
            Producto producto = control.buscarUnProducto(idProducto);

            if (pedido == null || cliente == null || producto == null) {
                throw new Exception("Error: no se encontraron los datos del pedido, cliente o producto.");
            }

            // 3️⃣ Actualizar valores
            pedido.setCliente(cliente);
            pedido.setProducto(producto);
            pedido.setCantidad(cantidad);
            pedido.setFechaHora(LocalDateTime.parse(fechaStr, DateTimeFormatter.ofPattern("yyyy-MM-dd")));

            // 4️⃣ Guardar cambios
            control.editarPedido(pedido);

            // 5️⃣ Redirigir al listado
            response.sendRedirect("SvPedidoListar");

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
        }
    }
}
