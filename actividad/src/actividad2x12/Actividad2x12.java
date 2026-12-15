package actividad2x12;
import java.util.Scanner;
public class Actividad2x12 {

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
    public static String invertirFrase(String frase) {
        String[] palabras = frase.split(" ");
        String invertida = "";

        for (int i = palabras.length - 1; i >= 0; i--) {
            invertida += palabras[i];

            if (i > 0) {
                invertida += " ";
            }
        }
        return invertida;
    }
    public static void main(String[] args) {

        String frase = leerFrase("¿Frase? ", 10, 60);

        System.out.println(
            "Frase Invertida: " + invertirFrase(frase));
    }
}

