package recursividade;

import java.math.BigInteger;

public class FibonacciIterativo {

    public static BigInteger calcularFibonacciIterativo(int n) {
        if (n <= 1) {
            return BigInteger.valueOf(n);
        }

        BigInteger a = BigInteger.valueOf(0);
        BigInteger b = BigInteger.valueOf(1);
        BigInteger temp;

        for (int i = 2; i <= n; i++) {
            temp = a.add(b);
            a = b;
            b = temp;
        }

        return b;
    }

    public static void main(String[] args) {
        int numero = 7;
        BigInteger resultado = calcularFibonacciIterativo(numero);
        System.out.println("O " + numero + "º termo de Fibonacci é: " + resultado);
    }
}