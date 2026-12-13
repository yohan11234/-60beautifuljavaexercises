/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.reproductormusica;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class ReproductorMusica {

 private ArrayList<String> canciones;

    public ReproductorMusica() {
        canciones = new ArrayList<>();
    }

    public void agregarCancion(String cancion) {
        canciones.add(cancion);
    }

    public void mostrarCanciones() {
        for (String cancion : canciones) {
            System.out.println(cancion);
        }
    }

    public static void main(String[] args) {
        ReproductorMusica reproductor =
                new ReproductorMusica();

        reproductor.agregarCancion("Cancion 1");
        reproductor.agregarCancion("Cancion 2");
        reproductor.agregarCancion("Cancion 3");

        reproductor.mostrarCanciones();
    }
}
