import java.util.*;

public class Unicos{
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n = teclado.nextInt();
        int i, v[] = new int [n];
        for (i = 0; i < n; i++){
            v[i] = teclado.nextInt();
        }
        int A[] = new int [1000+1];
        for (i = 0; i < n; i++){
            int j = v[i];
            A[j] = 1;
        }
        for (i = 0; i <= 1000; i++){
            if (A[i] == 1) {
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }
}