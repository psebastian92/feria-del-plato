package com.app.logica;

import java.io.Serializable;

import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cliente implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Basic
    private String nombre;
    private String apellido;
    private int edad;
    private String telefono;

    private String rol;     // Alumno, Profesor, Padre, Invitado...
    private String detalle; // Curso o materia (ej: "5°B", "Historia")

    // 🔹 Constructores
    public Cliente() {}

    public Cliente(String nombre, String apellido, int edad, String telefono, String rol, String detalle) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.telefono = telefono;
        this.rol = rol;
        this.detalle = detalle;
    }

    // 🔹 Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    // 🔹 toString()
    @Override
    public String toString() {
        String descripcion = rol;
        if (detalle != null && !detalle.isEmpty()) {
            descripcion += " - " + detalle;
        }
        return nombre + " " + apellido + " (" + descripcion + ")";
    }
}
