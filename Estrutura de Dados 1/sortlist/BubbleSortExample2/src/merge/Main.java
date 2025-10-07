package merge;
import static controllers.BuildSort.montar;
import static merge.MergeSort.mergeSort;

public class Main {
    public static void main(String[] args) {

        int vetor1[] = new int[50000];
        int vetor2[] = new int[100000];
        int vetor3[] = new int[150000];
        int vetor4[] = new int[200000];

        montar(vetor1);
        //imprimir(vetor1, "DESORDENADO");
        long tempoInicial = System.nanoTime();
        mergeSort(vetor1, 0, vetor1.length - 1);
        long tempoFinal = System.nanoTime();
        //imprimir(vetor1, "ORDENADO COM Merge SORT");
        long tempoTotal = tempoFinal - tempoInicial;
        double tempoTotalEmMs = (double) tempoTotal / 1_000_000;
        System.out.println("O tempo de exec. do Merge Sort foi de " + (long) tempoTotalEmMs + " milissegundos para 50000 elementos.");

        montar(vetor2);
        //imprimir(vetor2, "DESORDENADO");
        tempoInicial = System.nanoTime();
        mergeSort(vetor2, 0, vetor2.length - 1);
        tempoFinal = System.nanoTime();
        //imprimir(vetor2, "ORDENADO COM Merge SORT");
        tempoTotal = tempoFinal - tempoInicial;
        tempoTotalEmMs = (double) tempoTotal / 1_000_000;
        System.out.println("O tempo de exec. do Merge Sort foi de " + tempoTotalEmMs + " milissegundos para 100000 elementos.");

        montar(vetor3);
        //imprimir(vetor3, "DESORDENADO");
        tempoInicial = System.nanoTime();
        mergeSort(vetor3, 0, vetor3.length - 1);
        tempoFinal = System.nanoTime();
        //imprimir(vetor3, "ORDENADO COM Merge SORT");
        tempoTotal = tempoFinal - tempoInicial;
        tempoTotalEmMs = (double) tempoTotal / 1_000_000;
        System.out.println("O tempo de exec. do Merge Sort foi de " + tempoTotalEmMs + " milissegundos para 150000 elementos.");
        
        montar(vetor4);
        //imprimir(vetor4, "DESORDENADO");
        tempoInicial = System.nanoTime();
        mergeSort(vetor4, 0, vetor4.length - 1);
        tempoFinal = System.nanoTime();
        //imprimir(vetor4, "ORDENADO COM Merge SORT");
        tempoTotal = tempoFinal - tempoInicial;
        tempoTotalEmMs = (double) tempoTotal / 1_000_000;
        System.out.println("O tempo de exec. do Merge Sort foi de " + tempoTotalEmMs + " milissegundos para 200000 elementos.");
    
    }
}