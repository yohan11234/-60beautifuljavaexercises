/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tarjetacredito;

/**
 *
 * @author Usuario
 */
public class TarjetaCredito {
    
    private double limite;
    private double saldoUtilizado;

    public TarjetaCredito(double limite) {
        this.limite = limite;
        saldoUtilizado = 0;
    }

    public void comprar(double valor) {
        if (valor > 0 && saldoUtilizado + valor <= limite) {
            saldoUtilizado += valor;
            System.out.println("Compra realizada");
        } else {
            System.out.println("Compra rechazada");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Saldo utilizado: " + saldoUtilizado);
        System.out.println("Disponible: " + (limite - saldoUtilizado));
    }

    public static void main(String[] args) {
        TarjetaCredito tarjeta = new TarjetaCredito(500000);

        tarjeta.comprar(100000);
        tarjeta.mostrarSaldo();
    }
}

    
