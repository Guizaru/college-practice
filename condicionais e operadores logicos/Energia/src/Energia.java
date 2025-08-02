import java.util.*;

public class Energia {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner teclado = new Scanner(System.in);
        int consumoPorHora = teclado.nextInt();
        double valorPorHora = teclado.nextDouble();
        int bandeiras = teclado.nextInt();
        double valorFinal = 0;
        switch (bandeiras){
            case 1: valorFinal= consumoPorHora * valorPorHora;
                break;
            case 2: valorFinal = consumoPorHora * valorPorHora + (consumoPorHora * 0.015);
                break;
            case 3: valorFinal = consumoPorHora * valorPorHora + (consumoPorHora * 0.030);
                break;
            case 4: valorFinal = consumoPorHora* valorPorHora + (consumoPorHora * 0.045);
        }
        System.out.printf("Valor final: %.2f", valorFinal);

    }
}