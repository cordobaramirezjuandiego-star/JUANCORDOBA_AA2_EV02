package com.sena.productos.modelo;

/**
 * Clase Producto del módulo de inventario.
 * Sigue el diseño de la clase Producto visto en el componente formativo
 * (código, nombre y precio) y agrega la cantidad disponible en inventario.
 */
public class Producto {

    private int codigo;
    private String nombre;
    private double precio;
    private int cantidad;

    // Constructor vacío
    public Producto() {
    }

    // Constructor con todos los atributos
    public Producto(int codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Métodos accesores (get) y modificadores (set)
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // Valor total que tiene el producto en inventario
    public double calcularTotal() {
        return precio * cantidad;
    }
}
