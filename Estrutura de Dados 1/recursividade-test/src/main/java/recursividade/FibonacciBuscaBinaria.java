package recursividade;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FibonacciBuscaBinaria {

    public static void main(String[] args) {
        int limite = 20; // Gerar a sequência até o 20º termo
        
        // Passo 1: Gerar a sequência de Fibonacci de forma iterativa
        List<Long> fibonacciSequence = new ArrayList<>();
        fibonacciSequence.add(0L);
        fibonacciSequence.add(1L);

        for (int i = 2; i <= limite; i++) {
            long novoTermo = fibonacciSequence.get(i - 1) + fibonacciSequence.get(i - 2);
            fibonacciSequence.add(novoTermo);
        }

        System.out.println("Sequência de Fibonacci gerada: " + fibonacciSequence);

        // Passo 2: Usar a busca binária para encontrar um número
        long numeroParaBuscar = 6765L; // Exemplo: o 20º termo da sequência
        
        // O método Collections.binarySearch usa a busca binária
        // A lista DEVE estar ordenada, o que já é o caso da sequência de Fibonacci
        int indiceEncontrado = Collections.binarySearch(fibonacciSequence, numeroParaBuscar);

        if (indiceEncontrado >= 0) {
            System.out.println("Número " + numeroParaBuscar + " encontrado no índice: " + indiceEncontrado);
        } else {
            System.out.println("Número " + numeroParaBuscar + " não encontrado na sequência.");
        }
    }
}