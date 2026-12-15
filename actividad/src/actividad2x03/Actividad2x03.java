package actividad2x03;
import java.util.Scanner;

public class Actividad2x03 {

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

        int vocales = 0;
        int consonantes = 0;
        String letrasVocales = "";
        String letrasConsonantes = "";

        for (int i = 0; i < frase.length(); i++) {
            char letra = frase.charAt(i);

            if ("aeiouAEIOU".indexOf(letra) != -1) {
                vocales++;
                letrasVocales += letra;
            } else if ((letra >= 'a' && letra <= 'z')
                    || (letra >= 'A' && letra <= 'Z')
                    || letra == 'ñ' || letra == 'Ñ') {
                consonantes++;
                letrasConsonantes += letra;
            }
        }

        System.out.println("La frase tiene " + vocales + " letras vocales.");
        System.out.println("Letras Vocales: " + letrasVocales);
        System.out.println("La frase tiene " + consonantes + " letras consonantes.");
        System.out.println("Letras Consonantes: " + letrasConsonantes);
    }
}
