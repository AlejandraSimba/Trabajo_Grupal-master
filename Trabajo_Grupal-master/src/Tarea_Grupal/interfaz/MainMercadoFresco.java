package Tarea_Grupal.interfaz;


import Tarea_Grupal.modelo.ProductoNoPerecedero;
import Tarea_Grupal.modelo.ProductoPerecedero;
import Tarea_Grupal.negocio.Inventario;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class MainMercadoFresco {

    public static void main(String[] args) {

        Inventario inventario = new Inventario();
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        int opcion;

        do {
            System.out.println("\n===== TIENDA MERCADO FRESCO =====");
            System.out.println("1. Agregar producto no perecedero");
            System.out.println("2. Agregar producto perecedero");
            System.out.println("3. Listar productos");
            System.out.println("4. Buscar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Alertas de vencimiento");
            System.out.println("7. Productos vencidos bloqueados");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("ID: ");
                    String id1 = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre1 = scanner.nextLine();
                    System.out.print("Precio(,): ");
                    double precio1 = scanner.nextDouble();
                    System.out.print("Cantidad: ");
                    int cantidad1 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Categoria: ");
                    String categoria1 = scanner.nextLine();
                    inventario.agregarProducto(new ProductoNoPerecedero(id1, nombre1, precio1, cantidad1, categoria1));
                    break;

                case 2:
                    System.out.print("ID: ");
                    String id2 = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre2 = scanner.nextLine();
                    System.out.print("Precio (,): ");
                    double precio2 = scanner.nextDouble();
                    System.out.print("Cantidad: ");
                    int cantidad2 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Categoria: ");
                    String categoria2 = scanner.nextLine();
                    try {
                        System.out.print("Fecha de ingreso (dd/MM/yyyy): ");
                        Date fechaIngreso = formato.parse(scanner.nextLine());
                        System.out.print("Fecha de consumo preferente (dd/MM/yyyy): ");
                        Date fechaConsumo = formato.parse(scanner.nextLine());
                        System.out.print("Fecha de caducidad (dd/MM/yyyy): ");
                        Date fechaCaducidad = formato.parse(scanner.nextLine());
                        inventario.agregarProducto(new ProductoPerecedero(id2, nombre2, precio2, cantidad2, categoria2, fechaIngreso, fechaConsumo, fechaCaducidad));
                    } catch (Exception e) {
                        System.out.println("Fecha invalida. Use el formato dd/MM/yyyy.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- LISTADO DE PRODUCTOS ---");
                    inventario.listarProductos();
                    break;

                case 4:
                    System.out.print("Ingrese el ID del producto: ");
                    String idBuscar = scanner.nextLine();
                    var encontrado = inventario.buscarProducto(idBuscar);
                    if (encontrado != null) {
                        encontrado.mostrarInformacion();
                    }
                    break;

                case 5:
                    System.out.print("Ingrese el ID del producto a eliminar: ");
                    String idEliminar = scanner.nextLine();
                    inventario.eliminarProducto(idEliminar);
                    break;

                case 6:
                    inventario.alertarProximosAVencer();
                    break;

                case 7:
                    inventario.bloquearProductosVencidos();
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);

        scanner.close();
    }
}