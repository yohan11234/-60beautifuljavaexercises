/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionbiblioteca;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class GestionBiblioteca {

   
    private ArrayList<String> libros;

    public GestionBiblioteca() {
        libros = new ArrayList<>();
    }

    public void agregarLibro(String libro) {
        libros.add(libro);
    }

    public void mostrarLibros() {
        for (String libro : libros) {
            System.out.println("Libro: " + libro);
        }
    }

    public static void main(String[] args) {
        GestionBiblioteca biblioteca =
                new GestionBiblioteca();

        biblioteca.agregarLibro("Java");
        biblioteca.agregarLibro("Programación");
        biblioteca.agregarLibro("POO");

        biblioteca.mostrarLibros();
    }
}