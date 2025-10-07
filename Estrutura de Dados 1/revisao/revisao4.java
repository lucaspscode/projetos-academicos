package revisao;

import java.util.Scanner;

public class revisao4 {
    public static void main(String[] args) {
        int[] numeros = {1,5,10,15,20,25,30,35,40,45,50,55,60,65,70,75,80,85,90,95};
        Scanner scanner = new Scanner(System.in);

        char option;
        do {
            System.out.print("Digite o número que deseja procurar: ");
            int procurado = scanner.nextInt();

            int indice = -1;
            for (int i = 0; i < numeros.length; i++) {
                if (numeros[i] == procurado) {
                    indice = i;
                    break;
                }
            }

            System.out.println("Índice do número procurado: " + indice);

            System.out.print("\nDigite S para sair ou C para continuar: ");
            option = scanner.next().toUpperCase().charAt(0);
        } while (option != 'S');

        scanner.close();
    }
}