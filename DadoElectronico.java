/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dadoelectronico;
  import java.util.Random;
/**
 *
 * @author Usuario
 */
public class DadoElectronico {
    
    private int resultado;

    public void lanzarDado() {
        Random aleatorio = new Random();
        resultado = aleatorio.nextInt(6) + 1;
    }

    public void mostrarResultado() {
        System.out.println("Resultado del dado: " + resultado);
    }

    public static void main(String[] args) {
        DadoElectronico dado = new DadoElectronico();

        dado.lanzarDado();
        dado.mostrarResultado();
    }
}

  