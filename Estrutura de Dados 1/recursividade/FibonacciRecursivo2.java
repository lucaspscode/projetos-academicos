package recursividade;

public class FibonacciRecursivo2 {
    public static long fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int n = 7;
        System.out.println("O " + n + "º termo de Fibonacci é: " + fibonacci(n));
        
    }
}
