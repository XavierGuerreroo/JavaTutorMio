package com.xavier;

/**
 * Problema 3.11 – Conteo y porcentaje de votos
 *
 * Instrucciones para el alumno:
 * -------------------------------------------------------------
 * En una elección existen cuatro candidatos identificados con
 * los números 1, 2, 3 y 4.
 *
 * El programa debe:
 *
 * 1) Contar cuántos votos obtuvo cada candidato.
 * 2) Calcular el total de votos emitidos.
 * 3) Calcular el porcentaje de votos de cada candidato.
 * 4) Mostrar los resultados como indica el diagrama del libro.
 *
 * La entrada de datos finaliza cuando aparece un 0.
 */
public class Problema3_11 {

    /**
     * Procesa un arreglo de votos y muestra el resultado.
     * El valor 0 indica el fin de los datos.
     *
     * @param votos arreglo de votos (1 a 4, termina en 0)
     */
    public static void procesarVotos(int[] votos) {

        int can1 = 0, can2 = 0, can3 = 0, can4 = 0;

        // Conteo de votos
        for (int v : votos) {
            if (v == 0) {
                break;
            }

            if (v == 1) can1++;
            else if (v == 2) can2++;
            else if (v == 3) can3++;
            else if (v == 4) can4++;
        }

        int sumv = can1 + can2 + can3 + can4;

        double por1 = (can1 * 100.0) / sumv;
        double por2 = (can2 * 100.0) / sumv;
        double por3 = (can3 * 100.0) / sumv;
        double por4 = (can4 * 100.0) / sumv;

        // Salida (según el diagrama del libro)
        System.out.println("VOTO CANDIDATO 1: " + can1 + "  PORCENTAJE: " + por1);
        System.out.println("VOTO CANDIDATO 2: " + can2 + "  PORCENTAJE: " + por2);
        System.out.println("VOTO CANDIDATO 3: " + can3 + "  PORCENTAJE: " + por3);
        System.out.println("VOTO CANDIDATO 4: " + can4 + "  PORCENTAJE: " + por4);
        System.out.println("CANTIDAD VOTANTES: " + sumv);
    }

    // Main opcional (solo para prueba manual)
    public static void main(String[] args) {
        int[] votos = {1, 3, 1, 4, 2, 2, 1, 4, 1, 1, 2, 1, 3, 1, 4, 0};
        procesarVotos(votos);
    }
}
