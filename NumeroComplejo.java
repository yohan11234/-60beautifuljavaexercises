/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numerocomplejo;

/**
 *
 * @author Usuario
 */
public class NumeroComplejo {
    
    private double real;
    private double imaginario;

      public NumeroComplejo(double real, double imaginario) {
        this.real = real;
        this.imaginario = imaginario;
    }

    public NumeroComplejo sumar(NumeroComplejo otro) {
        return new NumeroComplejo(
                real + otro.real,
                imaginario + otro.imaginario
        );
    }

    public NumeroComplejo restar(NumeroComplejo otro) {
        return new NumeroComplejo(
                real - otro.real,
                imaginario - otro.imaginario
        );
    }

    public double calcularModulo() {
        return Math.sqrt(real * real + imaginario * imaginario);
    }

    public void mostrar() {
        System.out.println(real + " + " + imaginario + "i");
    }

    public static void main(String[] args) {

        NumeroComplejo n1 = new NumeroComplejo(5, 3);
        NumeroComplejo n2 = new NumeroComplejo(2, 1);

        NumeroComplejo suma = n1.sumar(n2);
        NumeroComplejo resta = n1.restar(n2);

        System.out.println("Suma:");
        suma.mostrar();

        System.out.println("Resta:");
        resta.mostrar();

        System.out.println("Módulo: " + n1.calcularModulo());
    }
}
