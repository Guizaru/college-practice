import java.util.*;

public class OrdenaLinha {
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
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner teclado = new Scanner(System.in);
        int nl = teclado.nextInt();
        int nc = teclado.nextInt();
        int[][] m = new int[nl][nc];
        for (int i = 0; i < nl; i++) {
            for (int j = 0; j < nc; j++) {
                m[i][j] = teclado.nextInt();
            }
        }
        for (int i = 0; i < nl; i++) {
            bubbleSort(m[i], nc); {
                for (int j = 0; j < nc; j++) {
                    System.out.print(m[i][j]+" ");
                }
                {
                    System.out.println();
                }
            }
        }
    }
}