package actividad2x16;
import java.util.Arrays;
import java.util.Scanner;
public class Actividad2x16 {
    static Scanner sc = new Scanner(System.in);

    static String leerPalabra(String m) {
        String p;
        do {
            System.out.print(m);
            p = sc.nextLine();
            if (!p.matches("[A-ZÑ]+"))
                System.out.println("La palabra debe contener solo letras mayúsculas sin espacios.");
        } while (!p.matches("[A-ZÑ]+"));
        return p;
    }

    static int contarApariciones(char l, String p) {
        int c = 0;
        for (char x : p.toCharArray())
            if (x == l) c++;
        return c;
    }

    static boolean sonAnagramas(String a, String b) {
        char[] x = a.toCharArray(), y = b.toCharArray();
        Arrays.sort(x);
        Arrays.sort(y);
        return Arrays.equals(x, y);
    }

    public static void main(String[] args) {
        String a = leerPalabra("¿Palabra 1? ");
        String b = leerPalabra("¿Palabra 2? ");

        if (sonAnagramas(a, b))
            System.out.println("Las palabras " + a + " y " + b + " son anagramas.");
        else
            System.out.println("Las palabras " + a + " y " + b + " no son anagramas.");
    }
}

