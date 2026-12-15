package actividad2x04;
import java.util.Scanner;

public class Actividad2x04 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerFrase(String mensaje, int maximo) {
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

        String pares = "";
        String impares = "";

        for (int i = 0; i < frase.length(); i++) {
            if (i % 2 == 0) {
                pares += frase.charAt(i);
            } else {
                impares += frase.charAt(i);
            }
        }

        System.out.println("Los caracteres de posiciones pares de la frase son:");
        System.out.println(pares);

        System.out.println("Los caracteres de posiciones impares de la frase son:");
        System.out.println(impares);
    }
}

