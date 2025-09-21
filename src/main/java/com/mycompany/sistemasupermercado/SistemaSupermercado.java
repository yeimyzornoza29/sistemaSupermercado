/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemasupermercado;

import java.util.Scanner;
public class SistemaSupermercado {

 
    static Scanner sc = new Scanner(System.in);
    static ListaProducto inventario = new ListaProducto();
    static listacarrito carrito = new listacarrito();

    public static void main(String[] args) {
        int opc;
        boolean salir = false;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Gestionar productos (CRUD)");
            System.out.println("2. Vender productos");
            System.out.println("3. Salir");
            System.out.print("Digite una opcion: ");
            opc = sc.nextInt();

            switch (opc) {
                case 1:
                    gestionarProductos();
                    break;
                case 2:
                    venderProductos();
                    break;
                case 3:
                    System.out.println("👋 Saliendo del programa...");
                    salir = true;
                    break;
                default:
                    System.out.println("⚠ Opción no válida.");
            }
        } while (!salir);
    }

    // Submenú CRUD de productos
    public static void gestionarProductos() {
        int opc;
        boolean volver = false;

        do {
            System.out.println("\n--- GESTION DE PRODUCTOS ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Editar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Volver al menu principal");
            System.out.print("Digite una opcion: ");
            opc = sc.nextInt();

            switch (opc) {
                case 1:
                    agregarProducto();
                    break;
                case 2:
                    inventario.listaDatos();
                    break;
                case 3:
                    System.out.print("Ingrese ID a buscar: ");
                    int idBuscar = sc.nextInt();
                    producto producto = inventario.buscar(idBuscar);
                    if (producto != null) {
                        System.out.println("Encontrado: " + producto);
                    } else {
                        System.out.println("  No existe producto con ese ID.");
                    }
                    break;
                case 4:
                    System.out.print("Ingrese ID a editar: ");
                    int idEditar = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();
                    System.out.print("Nuevo precio: ");
                    double nuevoPrecio = sc.nextDouble();
                    if (inventario.editar(idEditar, nuevoNombre, nuevoPrecio)) {
                        System.out.println("Producto editado.");
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;
                case 5:
                    System.out.print("Ingrese ID a eliminar: ");
                    int idEliminar = sc.nextInt();
                    if (inventario.eliminar(idEliminar)) {
                        System.out.println("Producto eliminado.");
                    } else {
                        System.out.println(" Producto no encontrado.");
                    }
                    break;
                case 6:
                    volver = true;
                    break;
                default:
                    System.out.println(" Opcion no válida.");
            }
        } while (!volver);
    }

    // Submenú de venta
    public static void venderProductos() {
        sc.nextLine(); // limpiar buffer
    System.out.print("Ingrese nombre del cliente: ");
    String nombre = sc.nextLine();
    System.out.print("Ingrese cedula del cliente: ");
    String cedula = sc.nextLine();

    usuario cliente = new usuario(nombre, cedula);

    int opc;
    boolean volver = false;

    do {
        System.out.println("\n--- VENTA DE PRODUCTOS ---");
        System.out.println("1. Agregar al carrito");
        System.out.println("2. Ver carrito");
        System.out.println("3. Finalizar compra");
        System.out.println("4. Volver al menu principal");
        System.out.print("Digite una opcion: ");
        opc = sc.nextInt();

        switch (opc) {
            case 1:
                System.out.print("Ingrese ID del producto: ");
                int id = sc.nextInt();
                producto p = inventario.buscar(id);
                if (p != null) {
                    carrito.agregarDato(p);
                    System.out.println(" Producto agregado al carrito.");
                } else {
                    System.out.println("Producto no encontrado.");
                }
                break;
            case 2:
                carrito.listaDatos();
                break;
            case 3:
                double total = carrito.calcularTotal();
                System.out.println("\n===== RESUMEN DE COMPRA =====");
                System.out.println("Cliente: " + cliente.nombre + " | Cedula: " + cliente.cedula);
                carrito.listaDatos();
                System.out.println("Total a pagar: " + total);
                volver = true; // salir de la venta después de finalizar
                break;
            case 4:
                volver = true;
                break;
            default:
                System.out.println(" Opcion no valida.");
        }
    } while (!volver);
}

    // Método para agregar productos al inventario
    public static void agregarProducto() {
        System.out.print("Ingrese ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // limpiar buffer
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese precio: ");
        double precio = sc.nextDouble();

        producto nuevo = new producto(id, nombre, precio);
        inventario.agregarProducto(nuevo);
    }
       }
