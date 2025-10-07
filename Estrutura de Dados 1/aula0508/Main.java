package aula0508;
import java.util.Arrays;
import java.util.stream.IntStream;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] vetor = {1,5,10,15,20,25,30,35,40,45,50,55,60,65,70,75,80,85,90,95};
        Scanner scanner = new Scanner(System.in);

            System.out.print("Digite o número que deseja procurar: ");
            int numero = scanner.nextInt();
          
         int indice = Buscar.buscar(vetor, numero);
         
         if(indice != -1) {
        	 System.out.println("Número encontrado na posição: "+indice);
         } else {
        	 System.out.println("Número não encontrado.");
         }         

        scanner.close();
    }
}