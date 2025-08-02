import java.util.*;

public class Ordenado {
    static Boolean isDecrescente(int v[], int n){
        int i;
        for (i = 0; i < n - 1; i++){
            if (v[i] < v[i+1]) {return false;}
        }
        return true;
    }
    static Boolean isCrescente(int v[], int n){
        int i;
        for (i = 0; i < n - 1; i++){
            if (v[i] > v[i+1]) {return false;}
        }
        return true;
    }
    static Boolean isOrdenado (int v[], int n) {
        return isCrescente(v,n) || isDecrescente(v,n);
    }
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        while (teclado.hasNext()){
            int n = teclado.nextInt();
            if (n == 0) {
                System.out.println("S");
            }
            else {
                int i, v[] = new int [n];
                for (i = 0; i < n; i++) {v[i] = teclado.nextInt();}
                if (isOrdenado(v,n)) {
                    System.out.println("S");
                }
                else {
                    System.out.println("N");
                }
            }

        }
    }
}