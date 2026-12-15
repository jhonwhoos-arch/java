package actividad1x02;

import java.util.Scanner;

public class Actividad1x02 {

    public static boolean esLetraMayuscula(char caracter) {
        return (caracter >= 'A' && caracter <= 'Z')
                || caracter == 'Ñ'
                || "ÁÉÍÓÚ".indexOf(caracter) >= 0;
    }

    public static boolean esLetraMinuscula(char caracter) {
        return (caracter >= 'a' && caracter <= 'z')
                || caracter == 'ñ'
                || "áéíóú".indexOf(caracter) >= 0;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("¿Carácter? ");
        char caracter = teclado.next().charAt(0);

        if (esLetraMayuscula(caracter)) {
            System.out.println("El carácter " + caracter
                    + " es una letra mayúscula.");
        } else if (esLetraMinuscula(caracter)) {
            System.out.println("El carácter " + caracter
                    + " es una letra minúscula.");
        } else {
            System.out.println("El carácter " + caracter
                    + " no es una letra.");
        }

        teclado.close();
    }
}

