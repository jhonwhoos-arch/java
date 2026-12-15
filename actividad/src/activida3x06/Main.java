package activida3x06;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[][] m = new int[8][8];
        Random r = new Random();
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                m[i][j] = r.nextInt(100) + 1;
                System.out.printf("%3d ", m[i][j]);
            }
            System.out.println();
        }

        System.out.print("Fila 1 (0-7): ");
        int a = sc.nextInt();
        System.out.print("Fila 2 (0-7): ");
        int b = sc.nextInt();

        int[] aux = m[a];
        m[a] = m[b];
        m[b] = aux;

        System.out.println("Matriz intercambiada:");
        for (int[] fila : m) {
            for (int n : fila) System.out.printf("%3d ", n);
            System.out.println();
        }
        sc.close();
    }
}
