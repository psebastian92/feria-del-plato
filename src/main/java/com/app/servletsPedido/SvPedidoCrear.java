package com.app.servletsPedido;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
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

@WebServlet(name = "SvPedidoCrear", urlPatterns = { "/SvPedidoCrear" })
public class SvPedidoCrear extends HttpServlet {
	private static final long serialVersionUID = 1L;

	ControladoraLogica control = new ControladoraLogica();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		List<Cliente> listaClientes = control.listarClientes();
		List<Producto> listaProductos = control.listarProductos();

		request.setAttribute("listaClientes", listaClientes);
		request.setAttribute("listaProductos", listaProductos);

		request.getRequestDispatcher("vistas/pedido-crear.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			int idCliente = Integer.parseInt(request.getParameter("clienteId"));
			String[] productosIds = request.getParameterValues("productoId");
			String[] cantidadesStr = request.getParameterValues("cantidad");

			if (productosIds == null || cantidadesStr == null) {
				throw new Exception("Debe seleccionar al menos un producto y su cantidad.");
			}

			Cliente cliente = control.buscarUnCliente(idCliente);
			if (cliente == null) {
				throw new Exception("Cliente no encontrado.");
			}

			List<Pedido> pedidosCreados = new ArrayList<>();

			for (int i = 0; i < productosIds.length; i++) {
				int idProducto = Integer.parseInt(productosIds[i]);
				int cantidad = Integer.parseInt(cantidadesStr[i]);

				Producto producto = control.buscarUnProducto(idProducto);
				if (producto == null)
					continue;

				Pedido pedido = new Pedido();
				pedido.setCliente(cliente);
				pedido.setProducto(producto);
				pedido.setCantidad(cantidad);
				pedido.setFechaHora(LocalDateTime.now());

				control.crearPedido(pedido);
				pedidosCreados.add(pedido);
			}

			if (pedidosCreados.isEmpty()) {
				throw new Exception("No se pudo crear el pedido.");
			}

			// Enviar la lista al JSP de comprobante
			request.setAttribute("pedidosCreados", pedidosCreados);
			request.setAttribute("mensaje", "✅ Pedido creado con éxito");
			request.getRequestDispatcher("vistas/pedido-comprobante.jsp").forward(request, response);

		} catch (Exception e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("vistas/error.jsp").forward(request, response);
		}
	}
}
