package activida3x02;
import java.util.Scanner;
public class Actividad3x02 {
    static Scanner sc = new Scanner(System.in);

    static boolean esValido(String c) {
        if (!c.matches("[ABC]\\d{5}[01].{2}"))
            return false;

        int anio = Integer.parseInt(c.substring(1, 5));
        return anio >= 1980 && anio <= 2020;
    }

    public static void main(String[] args) {
        int validos = 0;
        int[][] conteo = new int[3][2];

        for (int i = 1; i <= 10; i++) {
            System.out.print("¿Código de Producto " + i + "? ");
            String c = sc.nextLine();

            if (esValido(c)) {
                System.out.println("El Código de Producto es válido.");
                validos++;
                int cat = c.charAt(0) - 'A';
                int estado = c.charAt(5) - '0';
                conteo[cat][estado]++;
            } else {
                System.out.println("El Código de Producto no es válido.");
            }
        }

        System.out.println("\nCódigos Válidos: " + validos);

        for (int i = 0; i < 3; i++) {
            System.out.println("Productos Activos en Categoría " + (char)('A' + i)
                    + ": " + conteo[i][1]);
            System.out.println("Productos Inactivos en Categoría " + (char)('A' + i)
                    + ": " + conteo[i][0]);
        }
    }
}
