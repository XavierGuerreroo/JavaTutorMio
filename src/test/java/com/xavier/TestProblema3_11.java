package com.xavier;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.*;

public class TestProblema3_11 {

    @Test
    public void testSalidaProblema3_11() {

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(salida));

        int[] votos = {1, 3, 1, 4, 2, 2, 1, 4, 1, 1, 2, 1, 3, 1, 4, 0};
        Problema3_11.procesarVotos(votos);

        System.setOut(original);

        String output = salida.toString();

        assertTrue(output.contains("VOTO CANDIDATO 1"));
        assertTrue(output.contains("VOTO CANDIDATO 2"));
        assertTrue(output.contains("VOTO CANDIDATO 3"));
        assertTrue(output.contains("VOTO CANDIDATO 4"));
        assertTrue(output.contains("CANTIDAD VOTANTES"));
    }
}
