package Tarea_Grupal.modelo;

import java.util.Date;

public class ProductoPerecedero extends Producto {

    private Date fechaIngreso;
    private Date fechaConsumoPreferente;
    private Date fechaCaducidad;

    public ProductoPerecedero(String idProducto, String nombre, double precio, int cantidad, String categoria, Date fechaIngreso, Date fechaConsumoPreferente, Date fechaCaducidad) {
        super(idProducto, nombre, precio, cantidad, categoria);
        this.fechaIngreso = fechaIngreso;
        this.fechaConsumoPreferente = fechaConsumoPreferente;
        this.fechaCaducidad = fechaCaducidad;
    }

    public Date getFechaIngreso() { return fechaIngreso; }
    public Date getFechaConsumoPreferente() { return fechaConsumoPreferente; }
    public Date getFechaCaducidad() { return fechaCaducidad; }
    public void setFechaCaducidad(Date fechaCaducidad) { this.fechaCaducidad = fechaCaducidad; }

    public boolean estaVencido() {
        return fechaCaducidad.before(new Date());
    }

    public long diasParaVencer() {
        long diferencia = fechaCaducidad.getTime() - new Date().getTime();
        return diferencia / (1000 * 60 * 60 * 24);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("ID: " + getIdProducto() +
                " | Nombre: " + getNombre() +
                " | Precio : $" + getPrecio() +
                " | Cantidad: " + getCantidad() +
                " | Categoria: " + getCategoria() +
                " | Fecha Caducidad: " + fechaCaducidad +
                " | Tipo: Perecedero");
    }
}