package actividad2x06;

import java.util.Scanner;

public class Actividad2x06 {

    public static String leerFrase(String mensaje, int minimo, int maximo) {
        Scanner teclado = new Scanner(System.in);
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

        for (int i = 1; i <= frase.length(); i++) {
            System.out.println(frase.substring(0, i));
        }
    }
}

