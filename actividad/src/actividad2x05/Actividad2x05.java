package actividad2x05;
import java.util.Scanner;

public class Actividad2x05 {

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
        int opcion;

        do {
            System.out.println("(0) Salir del programa.");
            System.out.println("(1) Convertir todos los caracteres de una frase a letras mayúsculas.");
            System.out.println("(2) Convertir todos los caracteres de una frase a letras minúsculas.");
            System.out.print("¿Opción? ");

            while (!teclado.hasNextInt()) {
                teclado.nextLine();
                System.out.println("La opción de menú debe estar comprendida entre 0 y 2.");
                System.out.print("¿Opción? ");
            }

            opcion = teclado.nextInt();
            teclado.nextLine();

            if (opcion < 0 || opcion > 2) {
                System.out.println("La opción de menú debe estar comprendida entre 0 y 2.");
            } else if (opcion == 1) {
                String frase = leerFrase("¿Frase? ", 60);
                System.out.println("Frase en Mayúsculas: "
                        + frase.toUpperCase());
            } else if (opcion == 2) {
                String frase = leerFrase("¿Frase? ", 60);
                System.out.println("Frase en Minúsculas: "
                        + frase.toLowerCase());
            }

            System.out.println();

        } while (opcion != 0);

        teclado.close();
    }
}
