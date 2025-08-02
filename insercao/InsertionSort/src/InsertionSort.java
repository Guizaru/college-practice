import java.util.*;

public class InsertionSort {
    static void insertionSort(int v[], int n) {
        int j;
        int i = 0;
        int chave;
        for ( j = 1; j < n; j++) {
            chave = v[j];
            i = j - 1;
            while (i >=0 && chave < v[i]){
                v[i+1] = v[i];
                i = i - 1;
            }
            v[i+1] = chave;
        }
    }
    public static void main (String[]args){
        Scanner teclado = new Scanner(System.in);
        int i, n = teclado.nextInt();
        int v[] = new int [n];
        for (i = 0; i < n; i++){
            v[i] = teclado.nextInt();
        }
        insertionSort(v,n);
        for (i = 0; i < n; i++){
            System.out.print(v[i]+" ");
        }
        System.out.println();
    }
}































