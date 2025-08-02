import java.util.*;

public class Imc {
    static void imcResposta(float peso, float altura) {
        float imc = peso / (altura * altura);
        if (imc <= 16){
            System.out.println("Magreza grave");
        }
        else if ((imc >= 16) && (imc < 17)){
            System.out.println("Magreza moderada");
        }
        else if ((imc >= 17) && (imc < 18.5)){
            System.out.println("Magreza leve");
        }
        else if ((imc >= 18.5) && (imc <25)){
            System.out.println("Saudavel");
        }
        else if ((imc >= 25) && (imc < 30)){
            System.out.println("Sobrepeso");
        }
        else if ((imc >= 30 ) && (imc < 35)){
            System.out.println("Obesidade Grau I");
        }
        else if ((imc >= 35) && (imc < 40)){
            System.out.println("Obesidade Grau II (severa)");
        }
        else {
            System.out.println("Obesidade Grau III (morbida)");
        }

    }
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner teclado = new Scanner(System.in);
        float altura = teclado.nextFloat();
        float peso = teclado.nextFloat();
        imcResposta(peso,altura);
    }
}
