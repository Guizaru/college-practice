import java.util.*;

public class Pisos {
    static void pisos(int l, int c) {
        int tipo1 = 2 * l * c - (l + c) + 1;
        int tipo2 = 2 * (l + c) - 4;
        System.out.println(tipo1 + " " + tipo2);
    }
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int l = teclado.nextInt();
        int c = teclado.nextInt();
        pisos(l,c);
    }
}
