import java.util.Scanner;

public class numerosMarcianos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] mapaConversao = {0, 8, 9, 7, 3, 1, 2, 6, 4, 5};

        while (scanner.hasNext()) {
            String numeroMarciano = scanner.next();
            int numeroTerrestre = 0;

            for (int i = 0; i < numeroMarciano.length(); i++) {
                char digitoChar = numeroMarciano.charAt(i);
                int digitoMarciano = Character.getNumericValue(digitoChar);
                int digitoTerrestre = mapaConversao[digitoMarciano];
                numeroTerrestre = numeroTerrestre * 10 + digitoTerrestre;
            }

            System.out.println(numeroTerrestre);
        }

        System.out.println();
    }
}