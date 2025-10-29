package com.app.logica;

import java.time.LocalDate;
import java.util.List;

import com.app.persistencia.ControladoraPersistencia;

public class ControladoraLogica {

    // Se encarga de interactuar con la base de datos
    private ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    // ====================================================
    // ======= CLIENTE =======
    // ====================================================

    public void crearCliente(Cliente cli) throws Exception {
        if (cli == null) {
            throw new Exception("El cliente no puede ser nulo.");
        }
        if (cli.getNombre() == null || cli.getNombre().isEmpty()) {
            throw new Exception("Debe ingresar el nombre del cliente.");
        }
        if (cli.getApellido() == null || cli.getApellido().isEmpty()) {
            throw new Exception("Debe ingresar el apellido del cliente.");
        }
        if (cli.getEdad() < 10 || cli.getEdad() > 100) {
            throw new Exception("La edad del cliente debe estar entre 10 y 100 años.");
        }
        if (cli.getRol() == null || cli.getRol().isEmpty()) {
            throw new Exception("Debe indicar el rol del cliente (Alumno, Profesor, Directivo, etc.).");
        }

        // Validación extra: si es alumno, debe indicar el curso
        if (cli.getRol().equalsIgnoreCase("Alumno") &&
            (cli.getDetalle() == null || cli.getDetalle().isEmpty())) {
            throw new Exception("Debe indicar el curso del alumno.");
        }

        controlPersis.crearCliente(cli);
    }

    public Cliente buscarUnCliente(int id) {
        return controlPersis.buscarCliente(id);
    }

    public List<Cliente> listarClientes() {
        return controlPersis.buscarTodosLosClientes();
    }

    public void eliminarCliente(int id) throws Exception {
        Cliente cli = controlPersis.buscarCliente(id);
        if (cli == null) {
            throw new Exception("No existe un cliente con ID " + id);
        }
        controlPersis.eliminarCliente(id);
    }

    public void editarCliente(Cliente cli) throws Exception {
        Cliente existente = controlPersis.buscarCliente(cli.getId());
        if (existente == null) {
            throw new Exception("No existe un cliente con ID " + cli.getId());
        }

        crearCliente(cli); // reutiliza validaciones
        controlPersis.editarCliente(cli);
    }

    // ====================================================
    // ======= PRODUCTO =======
    // ====================================================

    public void crearProducto(Producto prod) throws Exception {
        if (prod == null) {
            throw new Exception("El producto no puede ser nulo.");
        }
        if (prod.getNombre() == null || prod.getNombre().isEmpty()) {
            throw new Exception("Debe ingresar un nombre para el producto.");
        }
        if (prod.getPrecio() <= 0) {
            throw new Exception("El precio debe ser mayor a cero.");
        }
        if (prod.getTipo() == null || prod.getTipo().isEmpty()) {
            throw new Exception("Debe indicar el tipo del producto (dulce, salado, bebida, etc.).");
        }

        controlPersis.crearProducto(prod);
    }

    public Producto buscarUnProducto(int id) {
        return controlPersis.buscarProducto(id);
    }

    public List<Producto> listarProductos() {
        return controlPersis.buscarTodosLosProductos();
    }

    public void eliminarProducto(int id) throws Exception {
        Producto prod = controlPersis.buscarProducto(id);
        if (prod == null) {
            throw new Exception("No existe un producto con ID " + id);
        }
        controlPersis.eliminarProducto(id);
    }

    public void editarProducto(Producto prod) throws Exception {
        Producto existente = controlPersis.buscarProducto(prod.getId());
        if (existente == null) {
            throw new Exception("No existe un producto con ID " + prod.getId());
        }

        crearProducto(prod); // valida nuevamente
        controlPersis.editarProducto(prod);
    }

    // ====================================================
    // ======= PEDIDO =======
    // ====================================================

    public void crearPedido(Pedido ped) throws Exception {
        if (ped == null) {
            throw new Exception("El pedido no puede ser nulo.");
        }
        if (ped.getCliente() == null) {
            throw new Exception("Debe seleccionar un cliente para el pedido.");
        }
        if (ped.getProducto() == null) {
            throw new Exception("Debe seleccionar un producto para el pedido.");
        }
        if (ped.getCantidad() <= 0) {
            throw new Exception("La cantidad debe ser mayor a 0.");
        }
        if (ped.getFecha() == null || ped.getFecha().isAfter(LocalDate.now())) {
            throw new Exception("La fecha del pedido debe ser válida (no puede ser futura).");
        }

        controlPersis.crearPedido(ped);
    }

    public Pedido buscarUnPedido(int id) {
        return controlPersis.buscarPedido(id);
    }

    public List<Pedido> listarPedidos() {
        return controlPersis.buscarTodosLosPedidos();
    }

    public void eliminarPedido(int id) throws Exception {
        Pedido ped = controlPersis.buscarPedido(id);
        if (ped == null) {
            throw new Exception("No existe un pedido con ID " + id);
        }
        controlPersis.eliminarPedido(id);
    }

    public void editarPedido(Pedido ped) throws Exception {
        Pedido existente = controlPersis.buscarPedido(ped.getId());
        if (existente == null) {
            throw new Exception("No existe un pedido con ID " + ped.getId());
        }

        crearPedido(ped); // valida otra vez
        controlPersis.editarPedido(ped);
    }
}
