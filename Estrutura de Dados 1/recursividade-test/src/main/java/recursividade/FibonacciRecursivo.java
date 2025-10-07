package recursividade;

import java.math.BigInteger;

public class FibonacciRecursivo {

    public static BigInteger calcularFibonacciRecursivo(int n) {
        if (n <= 1) {
            return BigInteger.valueOf(n);
        }
        
        return calcularFibonacciRecursivo(n - 1).add(calcularFibonacciRecursivo(n - 2));
    }

    public static void main(String[] args) {
        // Cuidado com valores grandes!
        int numero = 45; 
        BigInteger resultado = calcularFibonacciRecursivo(numero);
        System.out.println("O " + numero + "º termo de Fibonacci é: " + resultado);
    }
}