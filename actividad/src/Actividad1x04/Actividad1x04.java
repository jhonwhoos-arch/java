package Actividad1x04;

import java.util.Scanner;

public class Actividad1x04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese una letra: ");
        char letra = teclado.next().charAt(0);

        if (Character.isLetter(letra)) {
            System.out.println("Mayúscula: " + Character.toUpperCase(letra));
            System.out.println("Minúscula: " + Character.toLowerCase(letra));
        } else {
            System.out.println("Debe ingresar una letra.");
        }

        teclado.close();
    }
}
