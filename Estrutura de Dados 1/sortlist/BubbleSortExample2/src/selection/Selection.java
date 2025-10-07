package selection;

public class Selection {
    public static void selectionsort (int vetor[]) {

        int i, j, menor, aux;
        for (i=0; i < vetor.length; i++) {
             menor  = i;
             for (j=i+1; j < vetor.length; j++) {
               if (vetor[j] < vetor[menor])
                 menor = j;
             }
             aux = vetor[menor];
             vetor[menor] = vetor[i];
             vetor[i] = aux;
        }

    }
}
