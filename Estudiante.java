/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.estudiante;

/**
 *
 * @author Usuario
 */
public class Estudiante {
    
    private String nombre;
    private String codigo;
    private double[] notas = new double[4];

     public Estudiante(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
    }

    public void asignarNota(int posicion, double nota) {
        if (posicion >= 0 && posicion < 4 && nota >= 0 && nota <= 5) {
            notas[posicion] = nota;
        }
    }

    public double calcularPromedio() {
        double suma = 0;

        for (int i = 0; i < 4; i++) {
            suma += notas[i];
        }

        return suma / 4;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Código: " + codigo);
        System.out.println("Promedio: " + calcularPromedio());

        if (calcularPromedio() >= 3) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Deficiente");
        }
    }

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Yohan", "001");

        estudiante.asignarNota(0, 4.0);
        estudiante.asignarNota(1, 3.5);
        estudiante.asignarNota(2, 4.5);
        estudiante.asignarNota(3, 5.0);

        estudiante.mostrarDatos();
    }
}
