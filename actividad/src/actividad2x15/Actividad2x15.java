package actividad2x15;
import java.util.Scanner;
public class Actividad2x15 {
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

    static int contarApariciones(char l, String f) {
        int c = 0;
        for (char x : f.toCharArray())
            if (x == l) c++;
        return c;
    }

    public static void main(String[] args) {
        String f = leerFraseEnMayusculas("¿Frase? ");
        char[] v = {'A', 'E', 'I', 'O', 'U'};
        int max = 0;

        for (char l : v)
            max = Math.max(max, contarApariciones(l, f));

        System.out.print("Vocales con más apariciones: ");
        if (max == 0) System.out.println("0");
        else {
            for (char l : v)
                if (contarApariciones(l, f) == max)
                    System.out.print(l + " ");
            System.out.println("\nNúmero de apariciones: " + max);
        }
    }
}

