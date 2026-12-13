/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semaforointeligente;

/**
 *
 * @author Usuario
 */
public class SemaforoInteligente {

    private String color;
    private static final int TIEMPO = 30;

    public SemaforoInteligente() {
        color = "Rojo";
    }

    public void cambiarColor() {
        if (color.equals("Rojo")) {
            color = "Verde";
        } else if (color.equals("Verde")) {
            color = "Amarillo";
        } else {
            color = "Rojo";
        }
    }

    public void mostrarEstado() {
        System.out.println("Color: " + color);
        System.out.println("Tiempo: " + TIEMPO + " segundos");
    }

    public static void main(String[] args) {
        SemaforoInteligente semaforo =
                new SemaforoInteligente();

        semaforo.mostrarEstado();
        semaforo.cambiarColor();
        semaforo.mostrarEstado();
    }
}
    
   
