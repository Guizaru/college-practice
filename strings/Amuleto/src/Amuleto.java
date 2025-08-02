import java.util.Scanner;

public class Amuleto{

    static void amuleto(String s) {
        int i, j;
        for (j = 0; j < s.length(); j++) {
            for (i = 0; i < j; i++) {
                System.out.print(" ");
            }
            for (i = 0; i < s.length() - j; i++) {
                System.out.print(s.charAt(i) + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        while (teclado.hasNext()) { // EOF
            String n = teclado.next();
            amuleto( n );
        }
    }
}
