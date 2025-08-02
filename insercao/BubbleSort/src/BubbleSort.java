import java.util.*;

public class BubbleSort {
    static void bubbleSort(int v[], int n) {
        int i, j, aux;
        for ( i = 0; i < n - 1; i++){
            for ( j = 0; j < n - 1 - i; j++){
                if (v[j] > v[j+1]){
                    aux = v[j];
                    v[j] = v[j+1];
                    v[j+1] = aux;
                }
            }
        }
    }
    public static void main (String[]args){
        Scanner teclado = new Scanner (System.in);
        int i, n = teclado.nextInt();
        int v[] = new int [n];
        for (i = 0; i < n; i++){
            v[i] = teclado.nextInt();
        }
        bubbleSort(v,n);
        for (i = 0; i < n; i++){
            System.out.println(v[i]+" ");
        }
        System.out.println();
    }
}































