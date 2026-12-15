package activida3x05;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[][] m = new int[8][8];
        Random r = new Random();

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                m[i][j] = r.nextInt(100) + 1;
                System.out.printf("%4d", m[i][j]);
            }
            System.out.println();
        }

        for (int i = 0; i < 8; i++) {
            int s = 0;
            for (int j = 0; j < 8; j++) s += m[i][j];
            System.out.println("Fila " + i + ": " + s);
        }

        for (int j = 0; j < 8; j++) {
            int s = 0;
            for (int i = 0; i < 8; i++) s += m[i][j];
            System.out.println("Columna " + j + ": " + s);
        }
    }
}
