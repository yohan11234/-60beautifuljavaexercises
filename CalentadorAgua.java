/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calentadoragua;

/**
 *
 * @author Usuario
 */
public class CalentadorAgua {
    
    private double temperatura;
    private boolean encendido;

    public CalentadorAgua(double temperatura) {
        this.temperatura = temperatura;
        encendido = false;
    }

    public void encender() {
        encendido = true;
    }

    public void apagar() {
        encendido = false;
    }

    public void cambiarTemperatura(double temperatura) {
        if (temperatura >= 0 && temperatura <= 100) {
            this.temperatura = temperatura;
        }
    }

    public void mostrarEstado() {
        System.out.println("Temperatura: " + temperatura);
        System.out.println("Encendido: " + encendido);
    }

    public static void main(String[] args) {
        CalentadorAgua calentador = new CalentadorAgua(25);

        calentador.encender();
        calentador.cambiarTemperatura(60);
        calentador.mostrarEstado();
    }
}

    
