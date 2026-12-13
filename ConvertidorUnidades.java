/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.convertidorunidades;

/**
 *
 * @author Usuario
 */
public class ConvertidorUnidades {
    
    private ConvertidorUnidades() {
    
    public static double celsiusAFahrenheit(double c) {
       return (c * 9 / 5) + 32;
    }

    public static double fahrenheitACelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public static double metrosAMillas(double m) {
        return m / 1609.34;
    }

    public static double kilosALibras(double kg) {
        return kg * 2.20462;
    }

    public static void main(String[] args) {
        System.out.println("Celsius a Fahrenheit: "
                + celsiusAFahrenheit(30));

        System.out.println("Fahrenheit a Celsius: "
                + fahrenheitACelsius(86));

        System.out.println("Metros a millas: "
                + metrosAMillas(1000));

        System.out.println("Kilos a libras: "
                + kilosALibras(10));
    }
}
   
