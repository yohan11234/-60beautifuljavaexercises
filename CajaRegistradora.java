/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cajaregistradora;

/**
 *
 * @author Usuario
 */
public class CajaRegistradora {
    
 private double total;

    public void agregarProducto(double precio) {
        if (precio > 0) {
            total += precio;
        }
    }

    public void mostrarTotal() {
        System.out.println("Total de la compra: $" + total);
    }

    public static void main(String[] args) {
        CajaRegistradora caja = new CajaRegistradora();

        caja.agregarProducto(5000);
        caja.agregarProducto(10000);
        caja.agregarProducto(8000);

        caja.mostrarTotal();
    }
}
 
