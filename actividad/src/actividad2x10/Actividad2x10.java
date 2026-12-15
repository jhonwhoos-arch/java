package actividad2x10;
import java.util.Scanner;
public class Actividad2x10 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerFrase(String mensaje,
                                   int minimo, int maximo) {
        String frase;

        while (true) {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            if (frase.length() < minimo) {
                System.out.println(
                    "La frase debe tener " + minimo +
                    " caracteres como mínimo.");
            } else if (frase.length() > maximo) {
                System.out.println(
                    "La frase debe tener " + maximo +
                    " caracteres como máximo.");
            } else {
                return frase;
            }
        }
    }

    public static int contarEspacios(String frase) {
        int espacios = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == ' ') {
                espacios++;
            }
        }

        return espacios;
    }

    public static void main(String[] args) {
        String frase = leerFrase("¿Frase? ", 10, 60);

        String fraseLimpia = frase.trim();

        int cantidadEspacios = contarEspacios(fraseLimpia);
        int palabras = cantidadEspacios + 1;

        System.out.println(
            "La frase tiene " + palabras + " palabras.");
    }
}

