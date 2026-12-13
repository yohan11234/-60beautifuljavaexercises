/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.punto2d;

/**
 *
 * @author Usuario
 */
public class Punto2D {
    
    private double x;
    private double y;

    public Punto2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double calcularDistancia(Punto2D otro) {
        double dx = x - otro.x;
        double dy = y - otro.y;

        return Math.sqrt(dx * dx + dy * dy);
    }

    public static void main(String[] args) {
        Punto2D punto1 = new Punto2D(2, 3);
        Punto2D punto2 = new Punto2D(5, 7);

        System.out.println("Distancia: "
                + punto1.calcularDistancia(punto2));
    }
}

  
