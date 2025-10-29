package com.app.logica;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class Pedido implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDate fecha;
    private int cantidad;

    @ManyToOne
    private Cliente cliente;

    @ManyToOne
    private Producto producto;

    public Pedido() {}

    public Pedido(LocalDate fecha, int cantidad, Cliente alumno, Producto producto) {
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.cliente = alumno;
        this.producto = producto;
    }

    // Getters y Setters
    public int getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public double calcularTotal() {
        return cantidad * producto.getPrecio();
    }
}
