import java.util.Arrays;
import java.util.Random;

public class BubbleSortExample {

    // Método para imprimir o conteúdo de um vetor
    public static void imprimirVetor(int[] vetor) {
        System.out.println(Arrays.toString(vetor));
    }

    // Método que implementa o algoritmo Bubble Sort
    public static void bubbleSort(int[] vetor) {
        int n = vetor.length;
        // Laço externo para o número de passes
        for (int i = 0; i < n - 1; i++) {
            // Laço interno para percorrer e comparar os elementos
            for (int j = 0; j < n - i - 1; j++) {
                // Se o elemento atual for maior que o próximo, eles são trocados
                if (vetor[j] > vetor[j + 1]) {
                    // Troca os elementos de posição
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        // Cria um vetor de 10 posições
        int[] vetor = new int[10];
        Random random = new Random();

        // Preenche o vetor com 10 números aleatórios entre 0 e 99
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(100);
        }

        // Exibe o vetor antes da ordenação
        System.out.println("Vetor desordenado:");
        imprimirVetor(vetor);

        // Chama o método bubbleSort para ordenar o vetor
        bubbleSort(vetor);

        // Exibe o vetor após a ordenação
        System.out.println("\nVetor ordenado com Bubble Sort:");
        imprimirVetor(vetor);
    }
}