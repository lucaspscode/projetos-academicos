package controllers;

import java.util.Random;

public class BuildSort {
    public static void montar (int vetor[]) {

        Random aleatorio = new Random();
        aleatorio.setSeed(0);
        for (int i=0; i<vetor.length; i++)
                    vetor[i] = aleatorio.nextInt(9);

    }
}