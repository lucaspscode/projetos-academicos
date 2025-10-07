package revisao;

import java.util.Scanner;

public class revisao2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu peso em quilos: ");
        double peso = scanner.nextDouble();

        System.out.print("Digite sua altura em metros: ");
        double altura = scanner.nextDouble();

        int pesoGramas = (int) (peso * 1000);
        int alturaCentimetros = (int) (altura * 100);

        System.out.printf("Peso: %.2f kg (ou %d g)%n", peso, pesoGramas);
        System.out.printf("Altura: %.2f m (ou %d cm)%n", altura, alturaCentimetros);

        scanner.close();
    }
}