import java.util.*;

public class ReversoChar {
    public static void main (String [] args){
        Scanner teclado = new Scanner (System.in);
        int n = teclado.nextInt();
        char v[] = new char [n];
        int i;
        for (i = 0; i < n; i++){
            v[i] = teclado.next().charAt(0);
        }
        //reverso
        for (i = n-1; i >= 0; i--){
            System.out.print(v[i]+" ");
        }
    }
}