import java.util.Arrays;
import java.util.Random;

public class BubbleSortExample2 {

    public static void main(String[] args) {
        
        int[] vetor = new int[10];
        Random random = new Random();
     
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(100);
        }

        System.out.println("Vetor desordenado:");
        //System.out.println(Arrays.toString(vetor));

        for(int i = 1; i<vetor.length; i++){  
            System.out.println(Arrays.toString(vetor));          
            for(int j = 0; j<vetor.length-1; j++){
                
                if(vetor[j] > vetor[j + 1]){
                    int aux = vetor[j];
                    vetor[j] = vetor[j+1];
                    vetor[j+1] = aux;
                }
            }
        }

        System.out.println("\nVetor ordenado com Bubble Sort:");
        System.out.println(Arrays.toString(vetor));
    }
}