/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.matrizmatematica;

/**
 *
 * @author Usuario
 */
public class MatrizMatematica {

    private int[][] matriz;

    public MatrizMatematica() {
        matriz = new int[2][2];
    }

    public void llenarMatriz() {
        matriz[0][0] = 1;
        matriz[0][1] = 2;
        matriz[1][0] = 3;
        matriz[1][1] = 4;
    }

    public void mostrarMatriz() {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        MatrizMatematica m = new MatrizMatematica();

        m.llenarMatriz();
        m.mostrarMatriz();
    }
}
