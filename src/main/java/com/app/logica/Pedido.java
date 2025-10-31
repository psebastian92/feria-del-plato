package com.app.logica;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
public class Pedido implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDateTime fechaHora;
    private int cantidad;

    @ManyToOne
    private Cliente cliente;

    @ManyToOne
    private Producto producto;

    public Pedido() {}

    public Pedido(LocalDateTime fechaHora, int cantidad, Cliente alumno, Producto producto) {
        this.fechaHora = fechaHora;
        this.cantidad = cantidad;
        this.cliente = alumno;
        this.producto = producto;
    }

    // Getters y Setters
    public int getId() { return id; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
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
