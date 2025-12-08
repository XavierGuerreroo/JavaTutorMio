package com.xavier;

import java.util.Scanner;

/**
 * Práctica 3.20 – Recibos de la Compañía de Luz del Centro
 *
 * Instrucciones para el alumno:
 * --------------------------------------------------------
 * 1. Calcular el consumo en KVH.
 * 2. Determinar el costo según los rangos del libro.
 * 3. Imprimir un recibo por cliente.
 * 4. Acumular el total de cobros del período.
 */
public class Practica3_20 {

    /**
     * Calcula el costo según el consumo en KVH.
     *
     * @param consumo consumo de energía
     * @return costo a pagar
     */
    public static double calcularCosto(double consumo) {
        double costo;

        if (consumo <= 140) {
            costo = 35.0;
        } else if (consumo <= 310) {
            costo = 35.0 + (consumo - 140) * 0.98;
        } else {
            costo = 35.0 + 170 * 0.98 + (consumo - 310) * 0.67;
        }

        return costo;
    }

    /**
     * Genera el recibo de un cliente en texto.
     */
    public static String generarRecibo(String nombre, String direccion,
                                       double regIni, double regFin) {

        double consumo = regFin - regIni;
        double costo = calcularCosto(consumo);

        return
            "COMPAÑÍA DE LUZ DEL CENTRO\n" +
            nombre + "\n" +
            direccion + "\n" +
            "Consumo: " + consumo + " KVH\n" +
            "Costo: $" + String.format("%.2f", costo) + "\n";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0;

        while (true) {
            System.out.print("Nombre (n para salir): ");
            String nombre = sc.nextLine();
            if (nombre.equalsIgnoreCase("n")) break;

            System.out.print("Dirección: ");
            String direccion = sc.nextLine();

            System.out.print("Registro inicial: ");
            double regIni = sc.nextDouble();

            System.out.print("Registro final: ");
            double regFin = sc.nextDouble();
            sc.nextLine(); // limpiar buffer

            String recibo = generarRecibo(nombre, direccion, regIni, regFin);
            System.out.println(recibo);

            double consumo = regFin - regIni;
            total += calcularCosto(consumo);
        }

        System.out.println("Total del periodo: $" + String.format("%.2f", total));
        sc.close();
    }
}
