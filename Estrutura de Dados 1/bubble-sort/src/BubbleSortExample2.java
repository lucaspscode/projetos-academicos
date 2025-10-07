import java.util.Arrays;
import java.util.Random;

public class BubbleSortExample2 {

    public static void main(String[] args) {
        
        int[] vetor = new int[10];
        Random random = new Random();

        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(100);
        }

        // --- 2. Exibição do vetor desordenado ---
        System.out.println("Vetor desordenado:");
        System.out.println(Arrays.toString(vetor));

        // --- 3. Implementação do Bubble Sort diretamente no main ---
        int n = vetor.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    // Troca os elementos
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }
            }
        }

        // --- 4. Exibição do vetor ordenado ---
        System.out.println("\nVetor ordenado com Bubble Sort:");
        System.out.println(Arrays.toString(vetor));
    }
}