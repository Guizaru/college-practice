import java.util.Scanner;

public class Libertadores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < N; i++) {
            String[] p1 = scanner.nextLine().split(" x ");
            int m1 = Integer.parseInt(p1[0]);
            int v1 = Integer.parseInt(p1[1]);

            String[] p2 = scanner.nextLine().split(" x ");
            int m2 = Integer.parseInt(p2[0]);
            int v2 = Integer.parseInt(p2[1]);

            int pt1 = (m1 > v1 ? 3 : m1 == v1 ? 1 : 0) + (v2 > m2 ? 3 : v2 == m2 ? 1 : 0);
            int pt2 = (v1 > m1 ? 3 : v1 == m1 ? 1 : 0) + (m2 > v2 ? 3 : m2 == v2 ? 1 : 0);

            int gt1 = m1 + v2;
            int gt2 = v1 + m2;


            if (pt1 > pt2) {
                System.out.println("Time 1");
            } else if (pt2 > pt1) {
                System.out.println("Time 2");
            } else {
                int saldo1 = gt1 - gt2;
                int saldo2 = gt2 - gt1;

                if (saldo1 > saldo2) {
                    System.out.println("Time 1");
                } else if (saldo2 > saldo1) {
                    System.out.println("Time 2");
                } else {
                    if (v2 > v1) {
                        System.out.println("Time 1");
                    } else if (v1 > v2) {
                        System.out.println("Time 2");
                    } else {
                        System.out.println("Penaltis");
                    }
                }
            }
        }
        System.out.println();
    }
}