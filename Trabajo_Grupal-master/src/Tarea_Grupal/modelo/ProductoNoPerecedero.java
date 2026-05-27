package Tarea_Grupal.modelo;

public class ProductoNoPerecedero extends Producto {

    public ProductoNoPerecedero(String idProducto, String nombre, double precio, int cantidad, String categoria) {
        super(idProducto, nombre, precio, cantidad, categoria);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("ID: " + getIdProducto() +
                " | Nombre: " + getNombre() +
                " | Precio : $" + getPrecio() +
                " | Cantidad: " + getCantidad() +
                " | Categoria: " + getCategoria() +
                " | Tipo: No Perecedero");
    }
}