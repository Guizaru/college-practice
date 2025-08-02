import java.util.*;

public class MaiorQueMedia {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int n = teclado.nextInt();
        int v[] = new int [n];
        int i;
        double soma = 0;
        for (i = 0; i < n; i++){
            v[i] = teclado.nextInt();
            soma += v[i];
        }
        double media = soma / n ;
        int cont = 0;
        for ( i=0; i < n; i++){
            if (v[i] >= media){
                cont++;
            }
        }
        System.out.printf("%.2f\n", media);
        System.out.println(cont);
    }
}