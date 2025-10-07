package bubble;

public class Bubble {

public static void bubblesort (int vetor[]) {

        int i, j, aux;
        for (i=1; i < vetor.length; i++) {
           //flag = 0;
           for (j=0; j< vetor.length - i;j++) {
              if (vetor[j]>vetor[j+1]) {
                 aux = vetor[j];
                 vetor[j] = vetor[j+1];
                 vetor[j+1] = aux;
                 //flag = 1;
              }
           }
           //if (!flag) return;
        }
    }
}