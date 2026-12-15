package actividad2x08;

import java.util.Scanner;

public class Actividad2x08 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerNombreCompletoConDosPalabras(
            String mensaje) {

        String nombre;

        while (true) {
            System.out.print(mensaje);
            nombre = teclado.nextLine();

            if (nombre.startsWith(" ")) {
                System.out.println(
                    "El nombre completo no debe comenzar con un espacio en blanco.");
            }

            if (nombre.endsWith(" ")) {
                System.out.println(
                    "El nombre completo no debe terminar con un espacio en blanco.");
            }

            if (nombre.contains("  ")) {
                System.out.println(
                    "El nombre completo debe tener 1 espacio en blanco.");
            }

            if (!nombre.startsWith(" ")
                    && !nombre.endsWith(" ")
                    && !nombre.contains("  ")
                    && nombre.trim().matches("\\S+\\s\\S+")) {
                return nombre;
            }

            if (!nombre.startsWith(" ")
                    && !nombre.endsWith(" ")
                    && !nombre.contains("  ")) {
                System.out.println(
                    "El nombre completo debe tener exactamente dos palabras.");
            }
        }
    }

    public static void main(String[] args) {

        String nombre1 = leerNombreCompletoConDosPalabras(
                "¿Nombre Completo 1? ");

        String nombre2 = leerNombreCompletoConDosPalabras(
                "¿Nombre Completo 2? ");

        String[] partes1 = nombre1.split(" ");
        String[] partes2 = nombre2.split(" ");

        System.out.println(partes1[0] + " " + partes2[1]);
        System.out.println(partes2[0] + " " + partes1[1]);
    }
}

