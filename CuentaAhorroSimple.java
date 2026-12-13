/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cuentaahorrosimple;

/**
 *
 * @author Usuario
 */
public class CuentaAhorroSimple {
    
     private String titular;
    private double saldoActual;
    private double tasaInteresMensual;

     public CuentaAhorroSimple(String titular, double saldo, double tasa) {
        this.titular = titular;
        this.saldoActual = saldo;
        this.tasaInteresMensual = tasa;
    }

    public void aplicarInteresMensual() {
        saldoActual += saldoActual * tasaInteresMensual / 100;
    }

    public double simularMeses(int meses) {
        double saldo = saldoActual;

        for (int i = 0; i < meses; i++) {
            saldo += saldo * tasaInteresMensual / 100;
        }

        return saldo;
    }

    public static void main(String[] args) {
        CuentaAhorroSimple cuenta =
                new CuentaAhorroSimple("Yohan", 100000, 2);

        System.out.println("Titular: Yohan");
        System.out.println("Saldo actual: " + cuenta.saldoActual);
        System.out.println("Saldo a 12 meses: " + cuenta.simularMeses(12));
        System.out.println("Saldo a 24 meses: " + cuenta.simularMeses(24));
        System.out.println("Saldo a 36 meses: " + cuenta.simularMeses(36));
    }
}
