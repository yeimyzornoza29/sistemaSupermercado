/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemasupermercado;

import java.util.Scanner;
public class listacarrito {
  NodoCarrito cabeza;

    public listacarrito() {
        cabeza = null;
    }

    public void agregarDato(producto producto) {
        NodoCarrito nuevo = new NodoCarrito(producto);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoCarrito aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }
        System.out.println("Se ha agregado el producto: " + producto);
    }

    public void listaDatos() {
        if (cabeza == null) {
            System.out.println("No hay productos en el carrito.");
            return;
        }
        NodoCarrito aux = cabeza;
        while (aux != null) {
            System.out.println("Producto en el carrito: " + aux.producto);
            aux = aux.siguiente;
        }
    }

    public double calcularTotal() {
        double total = 0;
        NodoCarrito aux = cabeza;

        while (aux != null) {
            producto producto = aux.producto;
            double precio = producto.precio;
            total = total + precio;
            aux = aux.siguiente;
        }
        return total;
    }
}
  