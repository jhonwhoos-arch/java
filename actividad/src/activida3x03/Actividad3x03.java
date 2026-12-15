package activida3x03;
import java.util.Scanner;
public class Actividad3x03 {
    static Scanner sc = new Scanner(System.in);

    static boolean tieneFormatoValido(String c) {
        return c.matches("[BCDFGHJKLMNPQRSTVWXYZ]{6}-\\d{4}");
    }

    static boolean tieneContenidoValido(String c) {
        if (!tieneFormatoValido(c)) return false;

        String letras = c.substring(0, 6);
        String numeros = c.substring(7);

        boolean inicio = letras.startsWith("ZRG")
                || letras.startsWith("HSC")
                || letras.startsWith("TRL");

        boolean fin = letras.endsWith("PQ")
                || letras.endsWith("MD")
                || letras.endsWith("GR");

        int suma = 0;
        for (char n : numeros.toCharArray())
            suma += n - '0';

        return inicio && fin && suma >= 20;
    }

    public static void main(String[] args) {
        int validos = 0, invalidos = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("¿Código de Caracteres " + i + "? ");
            String c = sc.nextLine();

            if (!tieneFormatoValido(c)) {
                System.out.println("El formato del Código de Caracteres no es válido.");
                invalidos++;
            } else if (!tieneContenidoValido(c)) {
                System.out.println("El contenido del Código de Caracteres no es válido.");
                invalidos++;
            } else {
                System.out.println("El Código de Caracteres es válido.");
                validos++;
            }
        }

        System.out.println("\nCódigos Válidos: " + validos);
        System.out.println("Códigos Inválidos: " + invalidos);
    }
}

