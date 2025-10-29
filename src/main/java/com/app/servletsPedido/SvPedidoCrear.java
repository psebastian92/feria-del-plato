package com.app.servletsPedido;

import java.io.IOException;
import java.time.LocalDate;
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

@WebServlet(name = "SvPedidoCrear", urlPatterns = {"/SvPedidoCrear"})
public class SvPedidoCrear extends HttpServlet {
    private static final long serialVersionUID = 1L;

    ControladoraLogica control = new ControladoraLogica();

    // =========================================================
    // 🔹 GET: Mostrar formulario de creación de pedido
    // =========================================================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Listar clientes y productos disponibles
        List<Cliente> listaClientes = control.listarClientes();
        List<Producto> listaProductos = control.listarProductos();

        // Enviar listas al JSP
        request.setAttribute("listaClientes", listaClientes);
        request.setAttribute("listaProductos", listaProductos);

        // Redirigir al formulario JSP
        request.getRequestDispatcher("vistas/pedido-crear.jsp").forward(request, response);
    }

    // =========================================================
    // 🔹 POST: Crear nuevo pedido
    // =========================================================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1️⃣ Obtener datos del formulario
            int idCliente = Integer.parseInt(request.getParameter("cliente"));
            int idProducto = Integer.parseInt(request.getParameter("producto"));
            int cantidad = Integer.parseInt(request.getParameter("cantidad"));
            String fechaStr = request.getParameter("fecha");

            // 2️⃣ Parsear fecha
            LocalDate fecha = LocalDate.parse(fechaStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

            // 3️⃣ Buscar entidades asociadas
            Cliente cliente = control.buscarUnCliente(idCliente);
            Producto producto = control.buscarUnProducto(idProducto);

            if (cliente == null || producto == null) {
                throw new Exception("Cliente o producto no encontrado.");
            }

            // 4️⃣ Crear pedido
            Pedido pedido = new Pedido();
            pedido.setCliente(cliente);
            pedido.setProducto(producto);
            pedido.setCantidad(cantidad);
            pedido.setFecha(fecha);

            // 5️⃣ Guardar en base de datos
            control.crearPedido(pedido);

            // 6️⃣ Redirigir al listado de pedidos
            response.sendRedirect("SvPedidoListar");

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
        }
    }
}
