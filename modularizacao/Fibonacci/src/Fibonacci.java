import java.util.*;

public class Fibonacci{
    static int Fibonacci (int n){
        int a = 0, b = 1, c = -1, i;
        if (n < 3){
            if (n == 1 ){
                return a;
            }
            else if (n == 2) {
                return b;
            }
        }
        else {
            for (i = 3; i <=n; i++){
                c = a + b;
                a = b;
                b = c;

            }
        }
        return b;
    }
    public static void main(String[]args){
        Scanner teclado = new Scanner(System.in);
        int n = teclado.nextInt();
        System.out.println(Fibonacci(n));
    }
}
