/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.relojdigital;

/**
 *
 * @author Usuario
 */
public class RelojDigital {

     private int hora;
    private int minuto;
    private int segundo;
   
      public RelojDigital(int hora, int minuto, int segundo) {
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
    }

    public void avanzarSegundo() {
        segundo++;

        if (segundo == 60) {
            segundo = 0;
            minuto++;
        }

        if (minuto == 60) {
            minuto = 0;
            hora++;
        }

        if (hora == 24) {
            hora = 0;
        }
    }

    public void mostrarHora() {
        System.out.println(hora + ":" + minuto + ":" + segundo);
    }

    public static void main(String[] args) {
        RelojDigital reloj = new RelojDigital(23, 59, 59);

        reloj.mostrarHora();
        reloj.avanzarSegundo();
        reloj.mostrarHora();
    }
}
    

