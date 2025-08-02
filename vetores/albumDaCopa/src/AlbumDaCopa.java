import java.util.*;

public class AlbumDaCopa {
    public static void main (String [] args){
        Scanner teclado = new Scanner (System.in);
        int n = teclado.nextInt();
        boolean v[] = new boolean[n+1];
        int i, j  = teclado.nextInt();
        for (i = 0; i < j; i++){
            int k = teclado.nextInt();
            v[k] = true;
        }
        int cont = 0;
        for (i = 1; i <= n; i++){
            if (v[i] == false){
                cont++;
            }
        }
        System.out.println(cont);
    }

}
