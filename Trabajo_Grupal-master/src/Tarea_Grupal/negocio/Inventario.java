package Tarea_Grupal.negocio;

import Tarea_Grupal.modelo.Producto;
import Tarea_Grupal.modelo.ProductoPerecedero;
import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private List<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<Producto>();
    }

    // VALIDA SI EL ID YA EXISTE ANTES DE AGREGAR
    public void agregarProducto(Producto p) {
        boolean idDuplicado = false;

        // Ciclo tradicional para verificar si el ID ya estÃ¡ registrado
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getIdProducto().equals(p.getIdProducto())) {
                idDuplicado = true;
                break;
            }
        }

        if (idDuplicado) {
            System.out.println("Error: No se pudo agregar. El ID '" + p.getIdProducto() + "' ya existe en el inventario.");
        } else {
            productos.add(p);
            System.out.println("Producto agregado exitosamente: " + p.getNombre());
        }
    }

    // ELIMINA USANDO UN CICLO TRADICIONAL (SIN LAMBDAS)
    public void eliminarProducto(String idProducto) {
        boolean eliminado = false;

        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getIdProducto().equals(idProducto)) {
                productos.remove(i);
                eliminado = true;
                break; // Terminamos el ciclo ya que encontramos el producto
            }
        }

        if (eliminado) {
            System.out.println("Producto eliminado exitosamente.");
        } else {
            System.out.println("Error: No se encontro ningun producto con el ID especificado.");
        }
    }

    // BUSCA UN PRODUCTO POR SU ID
    public Producto buscarProducto(String idProducto) {
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            if (p.getIdProducto().equals(idProducto)) {
                return p;
            }
        }
        System.out.println("Producto no encontrado.");
        return null;
    }

    // LISTA TODOS LOS PRODUCTOS REGISTRADOS
    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            for (int i = 0; i < productos.size(); i++) {
                productos.get(i).mostrarInformacion();
            }
        }
    }

    // MUESTRA ALERTAS PARA PRODUCTOS QUE VENCEN EN 7 DÃAS O MENOS
    public void alertarProximosAVencer() {
        System.out.println("\n--- ALERTAS DE VENCIMIENTO ---");
        boolean hayAlertas = false;

        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            if (p instanceof ProductoPerecedero) {
                ProductoPerecedero pp = (ProductoPerecedero) p;
                long dias = pp.diasParaVencer();
                if (dias <= 7 && dias >= 0) {
                    System.out.println("ALERTA: " + pp.getNombre() + " vence en " + dias + " dias.");
                    hayAlertas = true;
                }
            }
        }

        if (!hayAlertas) {
            System.out.println("No hay productos proximos a vencer en los siguientes 7 dias.");
        }
    }

    // MUESTRA QUÃ‰ PRODUCTOS YA SE ENCUENTRAN CADUCADOS
    public void bloquearProductosVencidos() {
        System.out.println("\n--- PRODUCTOS VENCIDOS BLOQUEADOS ---");
        boolean hayVencidos = false;

        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            if (p instanceof ProductoPerecedero) {
                ProductoPerecedero pp = (ProductoPerecedero) p;
                if (pp.estaVencido()) {
                    System.out.println("BLOQUEADO: " + pp.getNombre() + " esta vencido y no puede ser vendido.");
                    hayVencidos = true;
                }
            }
        }

        if (!hayVencidos) {
            System.out.println("No se encontraron productos vencidos en el inventario.");
        }
    }
}