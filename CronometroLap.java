/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cronometrolap;

/**
 *
 * @author Usuario
 */
public class CronometroLap {
    
  private int[] tiempos;
    private int contador;

    public CronometroLap() {
        tiempos = new int[5];
        contador = 0;
    }

    public void registrarTiempo(int tiempo) {
        if (contador < tiempos.length && tiempo >= 0) {
            tiempos[contador] = tiempo;
            contador++;
        }
    }

    public void mostrarTiempos() {
        for (int i = 0; i < contador; i++) {
            System.out.println("Vuelta " + (i + 1)
                    + ": " + tiempos[i] + " segundos");
        }
    }

    public static void main(String[] args) {
        CronometroLap cronometro = new CronometroLap();

        cronometro.registrarTiempo(30);
        cronometro.registrarTiempo(25);
        cronometro.registrarTiempo(28);

        cronometro.mostrarTiempos();
    }
}
   
