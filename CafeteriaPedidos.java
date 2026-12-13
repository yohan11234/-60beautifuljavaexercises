/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cafeteriapedidos;

/**
 *
 * @author Usuario
 */
public class CafeteriaPedidos {
    
    private String producto;
    private double precio;
    private int cantidad;

    public CafeteriaPedidos(String producto, double precio) {
        this.producto = producto;
        this.precio = precio;
        this.cantidad = 1;
    }

    public CafeteriaPedidos(String producto,
            double precio, int cantidad) {
        this.producto = producto;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double calcularTotal() {
        return precio * cantidad;
    }

    public void mostrarPedido() {
        System.out.println("Producto: " + producto);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total: " + calcularTotal());
    }

    public static void main(String[] args) {
        CafeteriaPedidos pedido =
                new CafeteriaPedidos("Hamburguesa", 12000, 2);

        pedido.mostrarPedido();
    }
}

    
