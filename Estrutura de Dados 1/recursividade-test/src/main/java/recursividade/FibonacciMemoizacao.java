package recursividade;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public class FibonacciMemoizacao {

    private static final Map<Integer, BigInteger> cache = new HashMap<>();

    public static BigInteger calcularFibonacci(int n) {
        // 1. Caso base da recursão
        if (n <= 1) {
            return BigInteger.valueOf(n);
        }

        // 2. Verifica se o resultado já está no cache
        if (cache.containsKey(n)) {
            return cache.get(n);
        }

        // 3. Se não estiver no cache, calcula e armazena o resultado
        BigInteger resultado = calcularFibonacci(n - 1).add(calcularFibonacci(n - 2));
        cache.put(n, resultado);

        return resultado;
    }

    public static void main(String[] args) {
        // Agora você pode calcular termos maiores sem medo de StackOverflowError
        int numero = 45;
        BigInteger resultado = calcularFibonacci(numero);
        System.out.println("O " + numero + "º termo de Fibonacci é: " + resultado);
    }
}