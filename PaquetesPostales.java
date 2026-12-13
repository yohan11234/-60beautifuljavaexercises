/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.paquetespostales;

/**
 *
 * @author Usuario
 */
public class PaquetesPostales {
    
    private String destinatario;
    private double peso;
    private double costo;

    public PaquetesPostales(String destinatario, double peso) {
        this.destinatario = destinatario;
        this.peso = peso;
        this.costo = peso * 5000;
    }

    public void mostrarPaquete() {
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Costo: $" + costo);
    }

    @Override
    public String toString() {
        return "Paquete para " + destinatario;
    }

    public static void main(String[] args) {
        PaquetesPostales paquete =
                new PaquetesPostales("Yohan", 3);

        paquete.mostrarPaquete();
        System.out.println(paquete);
    }
}

    