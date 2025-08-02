import java.util.*;

public class SaltandoNuvens{
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n = teclado.nextInt();
        int i, v[] = new int [n];
        for (i = 0; i < n; i++){
            v[i] = teclado.nextInt();
        }
        i = 0;
        int saltos = 0;
        while (i < n-1) {
            if (i + 2 < n && v[i+2] == 0){
                i = i + 2;
            }
            else {
                i++;
            }
            saltos++;
        }
        System.out.println(saltos);
    }
}