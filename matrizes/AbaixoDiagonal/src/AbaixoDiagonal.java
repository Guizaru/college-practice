import java.util.*;

public class AbaixoDiagonal {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner teclado = new Scanner(System.in);
        char op = teclado.next().charAt(0);
        int n = teclado.nextInt();
        int[][] m = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = teclado.nextInt();
            }
        }
        //soma e media
        double soma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                soma += m[i][j];
            }
            if (op == 'S')  {
                System.out.printf("%.1f%n", soma);
            }
            else {
                System.out.printf("%.1f%n", soma/(n*(n-1)/2.0));
            }
        }
    }
}