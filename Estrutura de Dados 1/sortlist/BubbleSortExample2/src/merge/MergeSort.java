package merge;

public class MergeSort {

    public static void mergeSort(int A[], int p, int r){

        if (p < r) {
            int q = p + (r - p) / 2;
            mergeSort(A, p, q);
            mergeSort(A, q + 1, r);
            Merge.merge(A, p, q, r);
        }
    }
    
}

