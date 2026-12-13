/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.generadorcontrasenas;

import java.util.Random;
/**
 *
 * @author Usuario
 */
public class GeneradorContrasenas {
    
      private String contrasena;

    public void generarContrasena(int longitud) {
        String caracteres =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        Random random = new Random();
        contrasena = "";

        for (int i = 0; i < longitud; i++) {
            int posicion = random.nextInt(caracteres.length());
            contrasena += caracteres.charAt(posicion);
        }
    }

    public void mostrarContrasena() {
        System.out.println("Contraseña: " + contrasena);
    }

    public static void main(String[] args) {
        GeneradorContrasenas generador =
                new GeneradorContrasenas();

        generador.generarContrasena(8);
        generador.mostrarContrasena();
    }
}

    
    

  
