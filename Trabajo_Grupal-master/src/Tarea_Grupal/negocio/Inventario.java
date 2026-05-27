package Tarea_Grupal.negocio;

import Tarea_Grupal.modelo.Producto;
import Tarea_Grupal.modelo.ProductoPerecedero;

import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private List<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
        System.out.println("Producto agregado: " + p.getNombre());
    }

    public void eliminarProducto(String idProducto) {
        productos.removeIf(p -> p.getIdProducto().equals(idProducto));
        System.out.println("Producto eliminado.");
    }

    public Producto buscarProducto(String idProducto) {
        for (Producto p : productos) {
            if (p.getIdProducto().equals(idProducto)) {
                return p;
            }
        }
        System.out.println("Producto no encontrado.");
        return null;
    }

    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            for (Producto p : productos) {
                p.mostrarInformacion();
            }
        }
    }

    public void alertarProximosAVencer() {
        System.out.println("\n--- ALERTAS DE VENCIMIENTO ---");
        for (Producto p : productos) {
            if (p instanceof ProductoPerecedero) {
                ProductoPerecedero pp = (ProductoPerecedero) p;
                long dias = pp.diasParaVencer();
                if (dias <= 7 && dias >= 0) {
                    System.out.println("ALERTA: " + pp.getNombre() + " vence en " + dias + " dias.");
                }
            }
        }
    }

    public void bloquearProductosVencidos() {
        System.out.println("\n--- PRODUCTOS VENCIDOS BLOQUEADOS ---");
        for (Producto p : productos) {
            if (p instanceof ProductoPerecedero) {
                ProductoPerecedero pp = (ProductoPerecedero) p;
                if (pp.estaVencido()) {
                    System.out.println("BLOQUEADO: " + pp.getNombre() + " esta vencido y no puede ser vendido.");
                }
            }
        }
    }
}