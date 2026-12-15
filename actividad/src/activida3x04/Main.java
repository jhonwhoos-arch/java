package activida3x04;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static void leerMatriz(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print("Numero Entero (" + i + "," + j + ")? ");
                m[i][j] = sc.nextInt();
            }
        }
    }

    static void escribirMatriz(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            System.out.print("[");
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j]);
                if (j < m[i].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {
        int[][] matriz = new int[4][4];

        leerMatriz(matriz);

        System.out.println("\nMATRIZ:");
        escribirMatriz(matriz);

        int minimo = matriz[0][0];
        int maximo = matriz[0][0];
        int filaMin = 0, colMin = 0;
        int filaMax = 0, colMax = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (matriz[i][j] < minimo) {
                    minimo = matriz[i][j];
                    filaMin = i;
                    colMin = j;
                }
                if (matriz[i][j] > maximo) {
                    maximo = matriz[i][j];
                    filaMax = i;
                    colMax = j;
                }
            }
        }

        System.out.println("Minimo: " + minimo);
        System.out.println("Primera Posicion del Minimo: (" 
                           + filaMin + "," + colMin + ")");

        System.out.println("Maximo: " + maximo);
        System.out.println("Primera Posicion del Maximo: (" 
                           + filaMax + "," + colMax + ")");
    }
}

