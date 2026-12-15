package Actividad1x05;
import java.util.Scanner;

public class Actividad2x01 {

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

        int mayusculas = 0;
        int minusculas = 0;
        String letrasMayusculas = "";
        String letrasMinusculas = "";

        for (int i = 0; i < frase.length(); i++) {
            char letra = frase.charAt(i);

            if ((letra >= 'A' && letra <= 'Z') || letra == 'Ñ') {
                mayusculas++;
                letrasMayusculas += letra;
            } else if ((letra >= 'a' && letra <= 'z') || letra == 'ñ') {
                minusculas++;
                letrasMinusculas += letra;
            }
        }

        System.out.println("La frase tiene " + mayusculas + " letras mayúsculas.");
        System.out.println("Letras Mayúsculas: " + letrasMayusculas);

        System.out.println("La frase tiene " + minusculas + " letras minúsculas.");
        System.out.println("Letras Minúsculas: " + letrasMinusculas);
    }
}
