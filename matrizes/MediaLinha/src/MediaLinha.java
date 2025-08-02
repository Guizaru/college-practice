import java.util.*;

public class MediaLinha {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner teclado = new Scanner(System.in);
        int nl = teclado.nextInt();
        int nc = teclado.nextInt();
        double[][] m = new double[nl][nc];
        for (int i = 0; i < nl; i++) {
            for (int j = 0; j < nc; j++) {
                m[i][j] = teclado.nextDouble();
            }
        }
        for (int i = 0; i < nl; i++) {
            double soma = 0.0;
            for (int j = 0; j < nc; j++) {
                soma += m[i][j];
                System.out.printf("%.2f ", m[i][j]);
            }
            System.out.printf("%.2f", soma/nc);
            System.out.println();
        }
    }
}