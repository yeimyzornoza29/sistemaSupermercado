/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemasupermercado;

public class ListaProducto {
    Nodo cabeza;

    public ListaProducto() {
        cabeza = null;
    }

    // Crear producto (Agregar)
    public void agregarProducto(producto producto) {
        Nodo nuevo = new Nodo(producto);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
        System.out.println(" Producto agregado: " + producto);
    }

    // Leer (listar todos los productos)
    public void listaDatos() {
        if (cabeza == null) {
            System.out.println(" No hay productos en el inventario.");
            return;
        }
        Nodo aux = cabeza;
        while (aux != null) {
            System.out.println(aux.producto);
            aux = aux.siguiente;
        }
    }

    // Buscar producto por ID
    public producto buscar(int id) {
        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.producto.id == id) {
                return aux.producto;
            }
            aux = aux.siguiente;
        }
        return null;
    }

    // Editar producto (nombre y precio)
    public boolean editar(int id, String nuevoNombre, double nuevoPrecio) {
        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.producto.id == id) {
                aux.producto.nombre = nuevoNombre;
                aux.producto.precio = nuevoPrecio;
                return true;
            }
            aux = aux.siguiente;
        }
        return false;
    }

    // Eliminar producto por ID
    public boolean eliminar(int id) {
        if (cabeza == null) return false;

        if (cabeza.producto.id == id) {
            cabeza = cabeza.siguiente;
            return true;
        }

        Nodo aux = cabeza;
        while (aux.siguiente != null) {
            if (aux.siguiente.producto.id == id) {
                aux.siguiente = aux.siguiente.siguiente;
                return true;
            }
            aux = aux.siguiente;
        }
        return false;
    }
} 

