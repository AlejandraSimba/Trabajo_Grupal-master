package Tarea_Grupal.modelo;

import java.util.Date;

public abstract class Producto {

    private String idProducto;
    private String nombre;
    private double precio;
    private int cantidad;
    private String categoria;

    public Producto(String idProducto, String nombre, double precio, int cantidad, String categoria) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    public String getIdProducto() { return idProducto; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public String getCategoria() { return categoria; }

    public abstract void mostrarInformacion();
}