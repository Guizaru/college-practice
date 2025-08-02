import java.util.*;

public class Transcricao {
    static String codigos(char n) {
        switch (n) {
            case 'C': return "G";
            case 'G': return "C";
            case 'T': return "A";
            case 'A': return "U";
        }
        return "";
    }
    static void traduz (String s){
        int i;
        for (i =0; i < s.length(); i++){
            System.out.print(codigos(s.charAt(i)));
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        while (teclado.hasNext()) {
            String s = teclado.next();
            traduz(s);
        }
    }
}

