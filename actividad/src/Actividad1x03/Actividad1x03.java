package Actividad1x03;

import java.util.Scanner;

public class Actividad1x03 {

    public static boolean esSignoPuntuacion(char caracter) {
        return ".,;:()[]{}¿?¡!\"'-".indexOf(caracter) >= 0;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("¿Carácter? ");
        char caracter = teclado.next().charAt(0);

        if (esSignoPuntuacion(caracter)) {
            System.out.println("El carácter " + caracter
                    + " es un signo de puntuación.");
        } else {
            System.out.println("El carácter " + caracter
                    + " no es un signo de puntuación.");
        }

        teclado.close();
    }
}

