package com.sortlist;
import static com.sortlist.BuildSort.montar;
import static com.sortlist.Insertion.insertionsort;

public class Main {
    public static void main(String[] args) {

        int vetor1[] = new int[50000];
        int vetor2[] = new int[100000];
        int vetor3[] = new int[150000];
        int vetor4[] = new int[200000];

        montar(vetor1);
        //imprimir(vetor, "DESORDENADO");

        // Captura o tempo inicial em milissegundos
        long tempoInicial = System.nanoTime();

        insertionsort(vetor1);

        // Captura o tempo final em milissegundos
        long tempoFinal = System.nanoTime();

        //imprimir(vetor, "ORDENADO COM insertion SORT");

        // Calcula a diferença e imprime o resultado
        long tempoTotal = tempoFinal - tempoInicial;
        double tempoTotalEmMs = (double) tempoTotal / 1_000_000;
        System.out.println("O tempo de exec. do Insertion Sort foi de " + (long) tempoTotalEmMs + " milissegundos para 50000 elementos.");

        montar(vetor2);
        tempoInicial = System.nanoTime();
        insertionsort(vetor2);
        tempoFinal = System.nanoTime();
        tempoTotal = tempoFinal - tempoInicial;
        tempoTotalEmMs = (double) tempoTotal / 1_000_000;
        System.out.println("O tempo de exec. do Insertion Sort foi de " + tempoTotalEmMs + " milissegundos para 100000 elementos.");

        montar(vetor3);
        tempoInicial = System.nanoTime();
        insertionsort(vetor3);
        tempoFinal = System.nanoTime();
        tempoTotal = tempoFinal - tempoInicial;
        tempoTotalEmMs = (double) tempoTotal / 1_000_000;
        System.out.println("O tempo de exec. do Insertion Sort foi de " + tempoTotalEmMs + " milissegundos para 150000 elementos.");
        
        montar(vetor4);
        tempoInicial = System.nanoTime();
        insertionsort(vetor4);
        tempoFinal = System.nanoTime();
        tempoTotal = tempoFinal - tempoInicial;
        tempoTotalEmMs = (double) tempoTotal / 1_000_000;
        System.out.println("O tempo de exec. do Insertion Sort foi de " + tempoTotalEmMs + " milissegundos para 200000 elementos.");
    }
}