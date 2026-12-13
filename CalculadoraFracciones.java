/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadorafracciones;

/**
 *
 * @author Usuario
 */
public class CalculadoraFracciones {
    
     private int numerador;
    private int denominador;

    public CalculadoraFracciones(int n, int d) {
        numerador = n;
        denominador = d;
    }

    public double sumar(CalculadoraFracciones otra) {
        return (double) numerador / denominador
                + (double) otra.numerador / otra.denominador;
    }

    public double restar(CalculadoraFracciones otra) {
        return (double) numerador / denominador
                - (double) otra.numerador / otra.denominador;
    }

    public static void main(String[] args) {
        CalculadoraFracciones f1 =
                new CalculadoraFracciones(1, 2);

        CalculadoraFracciones f2 =
                new CalculadoraFracciones(1, 4);

        System.out.println("Suma: " + f1.sumar(f2));
        System.out.println("Resta: " + f1.restar(f2));
    }
}

    
