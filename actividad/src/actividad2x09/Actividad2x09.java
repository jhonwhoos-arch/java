package actividad2x09;
import java.util.Scanner;

public class Actividad2x09 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerNombreCompletoConTresPalabras(
            String mensaje) {

        String nombre;

        while (true) {
            System.out.print(mensaje);
            nombre = teclado.nextLine();

            boolean valido = true;

            if (nombre.startsWith(" ")) {
                System.out.println(
                    "El nombre completo no debe comenzar con un espacio en blanco.");
                valido = false;
            }

            if (nombre.endsWith(" ")) {
                System.out.println(
                    "El nombre completo no debe terminar con un espacio en blanco.");
                valido = false;
            }

            if (nombre.contains("  ")) {
                System.out.println(
                    "El nombre completo no debe contener 2 espacios en blanco seguidos.");
                valido = false;
            }

            if (valido) {
                String[] partes = nombre.split(" ");

                if (partes.length != 3) {
                    System.out.println(
                        "El nombre completo debe tener 2 espacios en blanco.");
                    valido = false;
                }
            }

            if (valido) {
                return nombre;
            }
        }
    }

    public static void main(String[] args) {

        String nombre = leerNombreCompletoConTresPalabras(
                "¿Nombre Completo? ");

        String[] partes = nombre.split(" ");

        System.out.println(
            partes[1] + " " + partes[2] + ", " + partes[0]);

        String iniciales = (
            partes[0].substring(0, 1)
            + partes[1].substring(0, 1)
            + partes[2].substring(0, 1)
        ).toUpperCase();

        System.out.println(iniciales);
    }
}

