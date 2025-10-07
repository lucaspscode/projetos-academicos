package recursividade;

public class FatorialRecursivo {

    public static long calcularFatorialRecursivo(int n) {
        // Condição de parada (caso base):
        // O fatorial de 0 e 1 é 1, que encerra a recursão
        if (n == 0 || n == 1) {
            return 1;
        }
        
        // Chamada recursiva: a função chama a si mesma com um valor menor
        return n * calcularFatorialRecursivo(n - 1);
    }

    public static void main(String[] args) {
        int numero = 4;
        long resultado = calcularFatorialRecursivo(numero);
        System.out.println("O fatorial de " + numero + " é: " + resultado);
    }
}