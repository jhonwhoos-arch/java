package actividad2x14;

import java.util.Scanner;

public class Actividad2x14 {
    static Scanner sc = new Scanner(System.in);

    static String leerFraseEnMayusculas(String m) {
        String f;
        do {
            System.out.print(m);
            f = sc.nextLine();
            if (!f.equals(f.toUpperCase()))
                System.out.println("La frase no debe contener ninguna letra minúscula.");
        } while (!f.equals(f.toUpperCase()));
        return f;
    }

    static int contarApariciones(String doble, String frase) {
        int c = 0;
        for (int i = 0; i < frase.length() - 1; i++)
            if (frase.substring(i, i + 2).equals(doble)) c++;
        return c;
    }

    public static void main(String[] args) {
        String f = leerFraseEnMayusculas("¿Frase? ");
        int total = 0;

        for (char l = 'A'; l <= 'Z'; l++) {
            String d = "" + l + l;
            int c = contarApariciones(d, f);
            if (c > 0) {
                System.out.println("La letra doble " + d + " aparece " + c + " veces.");
                total++;
            }
        }
        System.out.println("Letras dobles distintas: " + total);
    }
}

