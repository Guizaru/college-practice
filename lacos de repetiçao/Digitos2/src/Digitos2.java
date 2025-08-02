import java.util.*;

public class Digitos2{
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int i = teclado.nextInt();
        while (i > 0) {
            int d1 = i/1000; i=i%1000;
            int d2 = i/100; i=i%100;
            int d3 = i/10; i=i%10;
            int d4 = i;
            System.out.println(d1+" "+d2+" "+d3+" "+d4);
            i = teclado.nextInt();
        }
    }
}