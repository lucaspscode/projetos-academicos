import java.util.Arrays;
import java.util.Random;

public class SwapSort {

    public static void main(String[] args) {
        
        int[] vetor = new int[10];
        int n = vetor.length;
        Random random = new Random();
     
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(100);
        }

        System.out.println("Vetor desordenado:");
        System.out.println(Arrays.toString(vetor));

        for (int i = 0; i < n; i++) {

            //System.out.println(Arrays.toString(vetor));

            int min_index = i;
            for (int j = i+1; j < n; j++) {
                if (vetor[j] < vetor[min_index]) {
                    min_index = j;
                }
            }
            int temp = vetor[i];
            vetor[i] = vetor[min_index];
            vetor[min_index] = temp;
        }

        System.out.println("\nVetor ordenado com Swap Sort:");
        System.out.println(Arrays.toString(vetor));
    }
}