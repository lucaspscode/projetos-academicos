package revisao;

import java.util.Scanner;

public class revisao3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o tamanho do arquivo mp3 (em MB): ");
        double tamanhoComprimidoMB = scanner.nextDouble();

        double tamanhoOriginalMB = tamanhoComprimidoMB * 12;
        double tamanhoOriginalKB = tamanhoOriginalMB * 1024;
        double tamanhoOriginalB = tamanhoOriginalKB * 1024;
        double tamanhoOriginalGB = tamanhoOriginalMB / 1024;
        double tamanhoOriginalTB = tamanhoOriginalGB / 1024;

        System.out.printf("Tamanho original:\n");
        System.out.printf("%.2f MB\n", tamanhoOriginalMB);
        System.out.printf("%.2f KB\n", tamanhoOriginalKB);
        System.out.printf("%.2f B\n", tamanhoOriginalB);
        System.out.printf("%.4f GB\n", tamanhoOriginalGB);
        System.out.printf("%.6f TB\n", tamanhoOriginalTB);

        scanner.close();
    }
}