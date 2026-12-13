/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.procesotransaccional;

/**
 *
 * @author Usuario
 */
public class ProcesoTransaccional {
    
    private int idProceso = 0;
    private String nombreProceso;
    private static int contadorGlobalStatic = 0;
    
public ProcesoTransaccional(String nombre) {
        contadorGlobalStatic++;
        idProceso = contadorGlobalStatic;
        nombreProceso = nombre;
    }

    public void mostrarDatos() {
        System.out.println("ID: " + idProceso);
        System.out.println("Proceso: " + nombreProceso);
    }

    public static int obtenerTotalProcesosCreados() {
        return contadorGlobalStatic;
    }

    public static void main(String[] args) {

        ProcesoTransaccional p1 = new ProcesoTransaccional("Registro");
        ProcesoTransaccional p2 = new ProcesoTransaccional("Ventas");
        ProcesoTransaccional p3 = new ProcesoTransaccional("Compras");

        p1.mostrarDatos();
        p2.mostrarDatos();
        p3.mostrarDatos();

        System.out.println("Total de procesos: "
                + ProcesoTransaccional.obtenerTotalProcesosCreados());
    }
}

    

