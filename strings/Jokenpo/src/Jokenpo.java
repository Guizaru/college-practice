import java.util.*;

public class Jokenpo {
    static String jogada (String s1, String s2 ){
        switch (s1) {
            case "pedra":
                switch (s2) {
                    case "pedra": return "empate";
                    case "tesoura": return "jogador 1";
                    case "papel": return "jogador 2";
                }
                break;
            case "tesoura":
                switch (s2){
                    case "pedra": return "jogador 2";
                    case "tesoura": return "empate";
                    case "papel": return "jogador 1";
                }
                break;
            case "papel":
                switch (s2){
                    case "pedra": return "jogador 1";
                    case "tesoura": return "jogador 2";
                    case "papel": return "empate";
                }
                break;
        }
        return "Jogada Inválida"; //para caso um dos jogadores coloque uma palavra que não seja "pedra", "papel" ou "tesoura".
    }
    public static void main(String [] args ) {
        Scanner teclado = new Scanner (System.in);
        int n = teclado.nextInt();
        int i;
        for (i = 0; i < n; i++) {
            String s1 = teclado.next();
            String s2 = teclado.next();
            System.out.println(jogada (s1, s2));
        }
    }
}