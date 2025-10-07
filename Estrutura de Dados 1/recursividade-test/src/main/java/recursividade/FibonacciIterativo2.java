package recursividade;

public class FibonacciIterativo2 {
    public static long fibonacci(int n) {
        if (n <= 1) return n;

        long a = 0;
        long b = 1;
        long resultado = 0;

        for (int i = 2; i <= n; i++) {
            resultado = a + b;
            a = b;
            b = resultado;
        }

        return resultado;

        // F(n) = F(n-1) + F(n-2)  (para n ≥ 2)
        // a representa o valor de F(n-2)
        // b representa o valor de F(n-1)
        // resultado vai armazenar o valor atual de F(n)
    }

    public static void main(String[] args) {
        int n = 3;
        System.out.println("O " + n + "º termo de Fibonacci é: " + fibonacci(n));
    }
}
