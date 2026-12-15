package actividad2x07;

import java.util.Scanner;

public class Actividad2x07 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerFrase(String mensaje,
                                   int minimo, int maximo) {
        String frase;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            if (frase.length() < minimo) {
                System.out.println(
                    "La frase debe tener " + minimo +
                    " caracteres como mínimo."
                );
            } else if (frase.length() > maximo) {
                System.out.println(
                    "La frase debe tener " + maximo +
                    " caracteres como máximo."
                );
            }

        } while (frase.length() < minimo ||
                 frase.length() > maximo);

        return frase;
    }

    public static void main(String[] args) {

        String frase = leerFrase("¿Frase? ", 10, 40);
        String rotacion;

        System.out.println("\nRotaciones hacia la derecha:");
        rotacion = frase;

        for (int i = 0; i < frase.length(); i++) {
            System.out.println(rotacion);

            rotacion = rotacion.charAt(rotacion.length() - 1)
                    + rotacion.substring(0, rotacion.length() - 1);
        }

        System.out.println("\nRotaciones hacia la izquierda:");
        rotacion = frase;

        for (int i = 0; i < frase.length(); i++) {
            System.out.println(rotacion);

            rotacion = rotacion.substring(1)
                    + rotacion.charAt(0);
        }
    }
}

