package com.app.persistencia;

import java.util.List;

import com.app.logica.Cliente;
import com.app.logica.Producto;
import com.app.logica.Pedido;

public class ControladoraPersistencia {

    // ============================
    //       CONTROLADORES JPA
    // ============================
    ClienteJpaController clienteJpa = new ClienteJpaController();
    ProductoJpaController productoJpa = new ProductoJpaController();
    PedidoJpaController pedidoJpa = new PedidoJpaController();

    // ============================
    //          CLIENTE
    // ============================

    public void crearCliente(Cliente cli) {
        clienteJpa.crear(cli);
    }

    public Cliente buscarCliente(int id) {
        return clienteJpa.buscarUnoSolo(id);
    }

    public List<Cliente> buscarTodosLosClientes() {
        return clienteJpa.buscarTodos();
    }

    public void eliminarCliente(int id) {
        clienteJpa.destruir(id);
    }

    public void editarCliente(Cliente cli) {
        clienteJpa.editar(cli);
    }

    // ============================
    //          PRODUCTO
    // ============================

    public void crearProducto(Producto prod) {
        productoJpa.crear(prod);
    }

    public Producto buscarProducto(int id) {
        return productoJpa.buscarUnoSolo(id);
    }

    public List<Producto> buscarTodosLosProductos() {
        return productoJpa.buscarTodos();
    }

    public void eliminarProducto(int id) {
        productoJpa.destruir(id);
    }

    public void editarProducto(Producto prod) {
        productoJpa.editar(prod);
    }

    // ============================
    //          PEDIDO
    // ============================

    public void crearPedido(Pedido ped) {
        pedidoJpa.crear(ped);
    }

    public Pedido buscarPedido(int id) {
        return pedidoJpa.buscarUnoSolo(id);
    }

    public List<Pedido> buscarTodosLosPedidos() {
        return pedidoJpa.buscarTodos();
    }

    public void eliminarPedido(int id) {
        pedidoJpa.destruir(id);
    }

    public void editarPedido(Pedido ped) {
        pedidoJpa.editar(ped);
    }
}
