package selection;
import static controllers.BuildSort.montar;
import static selection.Selection.selectionsort;

public class Main {
    public static void main(String[] args) {

        int vetor1[] = new int[50000];
        int vetor2[] = new int[100000];
        int vetor3[] = new int[150000];
        int vetor4[] = new int[200000];

        montar(vetor1);
        //imprimir(vetor, "DESORDENADO");

        // Captura o tempo inicial em milissegundos
        long tempoInicial = System.currentTimeMillis();

        selectionsort(vetor1);

        // Captura o tempo final em milissegundos
        long tempoFinal = System.currentTimeMillis();

        //imprimir(vetor, "ORDENADO COM selection SORT");

        // Calcula a diferença e imprime o resultado
        long tempoTotal = tempoFinal - tempoInicial;
        System.out.println("O tempo de exec. do selection Sort foi de " + tempoTotal + " milissegundos para 50000 elementos.");

        montar(vetor2);
        tempoInicial = System.currentTimeMillis();
        selectionsort(vetor2);
        tempoFinal = System.currentTimeMillis();
        tempoTotal = tempoFinal - tempoInicial;
        System.out.println("O tempo de exec. do selection Sort foi de " + tempoTotal + " milissegundos para 100000 elementos.");

        montar(vetor3);
        tempoInicial = System.currentTimeMillis();
        selectionsort(vetor3);
        tempoFinal = System.currentTimeMillis();
        tempoTotal = tempoFinal - tempoInicial;
        System.out.println("O tempo de exec. do selection Sort foi de " + tempoTotal + " milissegundos para 150000 elementos.");
        
        montar(vetor4);
        tempoInicial = System.currentTimeMillis();
        selectionsort(vetor4);
        tempoFinal = System.currentTimeMillis();
        tempoTotal = tempoFinal - tempoInicial;
        System.out.println("O tempo de exec. do selection Sort foi de " + tempoTotal + " milissegundos para 200000 elementos.");
    }
}