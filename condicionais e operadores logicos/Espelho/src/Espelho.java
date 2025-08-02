import java.util.*;

public class Espelho {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int n1 = teclado.nextInt();
        int n2 = teclado.nextInt();

        int d11, d12, d13, d14, d21, d22, d23, d24;
        d11 = n1 / 1000; n1 = n1 % 1000;
        d12 = n1 / 100; n1 = n1 % 100;
        d13 = n1 / 10;
        d14 = n1 % 10;
        d21 = n2 / 1000; n2 = n2 % 1000;
        d22 = n2 / 100; n2 = n2 % 100;
        d23 = n2/ 10;
        d24 = n2 % 10;

        if (d11==d24 && d12==d23 && d13==d22 && d14==d21) {
            System.out.println("espelho");
        }

        else {
            System.out.println ("nao espelho");
        }
    }
}
