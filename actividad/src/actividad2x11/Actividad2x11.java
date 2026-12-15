package actividad2x11;
import java.util.Scanner;
public class Actividad2x11 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerPalabra(String mensaje) {
        String palabra;

        while (true) {
            System.out.print(mensaje);
            palabra = teclado.nextLine();

            if (palabra.isEmpty() || palabra.matches(".*\\s.*")) {
                System.out.println(
                    "La palabra no debe contener ningún espacio en blanco.");
            } else {
                return palabra;
            }
        }
    }

    public static String invertirPalabra(String palabra) {
        String invertida = "";

        for (int i = palabra.length() - 1; i >= 0; i--) {
            invertida += palabra.charAt(i);
        }

        return invertida;
    }

    public static void main(String[] args) {
        String palabra = leerPalabra("¿Palabra? ");

        String invertida = invertirPalabra(palabra);

        System.out.println("Palabra Invertida: " + invertida);

        if (palabra.equalsIgnoreCase(invertida)) {
            System.out.println(
                "La palabra " + palabra + " es palíndroma.");
        } else {
            System.out.println(
                "La palabra " + palabra + " no es palíndroma.");
        }
    }
}

