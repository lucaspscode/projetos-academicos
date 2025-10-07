import java.util.Arrays;
import java.util.Random;

public class InsertionSort {

    public static void main(String[] args) {
        
        int[] vetor = new int[10];
        int n = vetor.length;
        Random random = new Random();
     
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(100);
        }

        System.out.println("Vetor desordenado:");
        System.out.println(Arrays.toString(vetor));

        for (int i = 1; i < n; i++) {
            int key = vetor[i];
            int j = i - 1;

            while (j >= 0 && vetor[j] > key) {
                vetor[j + 1] = vetor[j];
                j = j - 1;
            }
            vetor[j + 1] = key;
        }

        System.out.println("\nVetor ordenado com Swap Sort:");
        System.out.println(Arrays.toString(vetor));
    }
}