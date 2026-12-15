package actividad2x13;
import java.util.Scanner;
public class Actividad2x13 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerFraseEnMayusculas(String mensaje) {
        String frase;

        while (true) {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            boolean tieneMinusculas = false;

            for (int i = 0; i < frase.length(); i++) {
                if (Character.isLowerCase(frase.charAt(i))) {
                    tieneMinusculas = true;
                    break;
                }
            }
            if (!tieneMinusculas) {
                return frase;
            }

            System.out.println(
                "La frase no debe contener ninguna letra minúscula.");
        }
    }
    public static int contarApariciones(char letra, String frase) {
        int contador = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == letra) {
                contador++;
            }
        }

        return contador;
    }
    public static void main(String[] args) {

        String frase = leerFraseEnMayusculas("¿Frase? ");

        String letras = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZÁÉÍÓÚÜ";
        int distintas = 0;

        for (int i = 0; i < letras.length(); i++) {
            char letra = letras.charAt(i);

            if (contarApariciones(letra, frase) > 0) {
                distintas++;
            }
        }

        System.out.println(
            "La frase tiene " + distintas + " letras distintas:");
        for (int i = 0; i < letras.length(); i++) {
            char letra = letras.charAt(i);
            int cantidad = contarApariciones(letra, frase);

            if (cantidad > 0) {
                System.out.println(
                    "La letra " + letra + " aparece " + cantidad +
                    (cantidad == 1 ? " vez." : " veces."));
            }
        }
    }
}

