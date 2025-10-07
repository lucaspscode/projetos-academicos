package com.sortlist;

public class PrintSort {

    public static void imprimir (int vetor[], String msg) {

        int i;
        System.out.println(msg);
        for (i=0; i<vetor.length; i++)
            System.out.printf("%d ", vetor[i]);
        System.out.println();
    }
}