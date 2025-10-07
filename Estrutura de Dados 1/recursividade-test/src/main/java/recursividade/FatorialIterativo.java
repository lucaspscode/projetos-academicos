package recursividade;

public class FatorialIterativo {

    public static long calcularFatorialIterativo(int n) {
        // Validação básica: O fatorial de 0 é 1
        if (n == 0) {
            return 1;
        }

        long resultado = 1;
        // Loop para multiplicar os números de 1 até n
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public static void main(String[] args) {
        int numero = 50;
        long resultado = calcularFatorialIterativo(numero);
        System.out.println("O fatorial de " + numero + " é: " + resultado);
    }
}