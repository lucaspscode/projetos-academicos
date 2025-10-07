import java.util.Arrays;
import java.util.Random;

public class SelectionSort {

    public static void main(String[] args) {
        
        int[] vetor = new int[10];
        int n = vetor.length;
        Random random = new Random();
     
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(100);
        }

        System.out.println("Vetor desordenado:");
        System.out.println(Arrays.toString(vetor));

        for (int i = 0; i < n-1; i++) {

            //System.out.println(Arrays.toString(vetor)); 

            int min_index = i;
            for (int j = i+1; j < n-1; j++) {
                if (vetor[j] < vetor[min_index]) {
                    min_index = j;
                }
            }
            int min_value = vetor[min_index];
            for (int k = min_index; k > i; k--) {
                vetor[k] = vetor[k-1];
            }
            vetor[i] = min_value;
        }

        System.out.println("\nVetor ordenado com Selection Sort:");
        System.out.println(Arrays.toString(vetor));
    }
}