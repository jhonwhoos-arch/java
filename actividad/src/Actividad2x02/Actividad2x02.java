package Actividad2x02;
import java.util.Scanner;

public class Actividad2x02 {

    public static String leerFrase(String mensaje, int maximo) {
        Scanner teclado = new Scanner(System.in);
        String frase;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            if (frase.length() > maximo) {
                System.out.println("La frase debe tener 60 caracteres como máximo.");
            }

        } while (frase.length() > maximo);

        return frase;
    }

    public static void main(String[] args) {
        String frase = leerFrase("¿Frase? ", 60);

        int cantidad = 0;
        String signos = "";

        for (int i = 0; i < frase.length(); i++) {
            char letra = frase.charAt(i);

            if (".,;:-\"()[]{}¿?¡!'".indexOf(letra) != -1) {
                cantidad++;
                signos += letra;
            }
        }

        System.out.println("La frase tiene " + cantidad + " signos de puntuación.");
        System.out.println("Signos de Puntuación: " + signos);
    }
}