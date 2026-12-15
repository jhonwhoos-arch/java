package activida3x01;
import java.util.Scanner;
public class Actividad3x01 {
    static Scanner sc = new Scanner(System.in);

    static boolean esValido(String codigo) {
        if (!codigo.matches("\\d{4}[12][HM]"))
            return false;

        int anio = Integer.parseInt(codigo.substring(0, 4));
        return anio >= 1990 && anio <= 1995;
    }

    public static void main(String[] args) {
        String codigo;
        int validos = 0, h1 = 0, m1 = 0, h2 = 0, m2 = 0;

        do {
            System.out.print("¿Código de Alumno (000000 para salir)? ");
            codigo = sc.nextLine();

            if (codigo.equals("000000"))
                break;

            if (esValido(codigo)) {
                System.out.println("El código de Alumno es válido.");
                validos++;

                char curso = codigo.charAt(4);
                char sexo = codigo.charAt(5);

                if (curso == '1' && sexo == 'H') h1++;
                if (curso == '1' && sexo == 'M') m1++;
                if (curso == '2' && sexo == 'H') h2++;
                if (curso == '2' && sexo == 'M') m2++;
            } else {
                System.out.println("El código de Alumno no es válido.");
            }
            
        } while (true);

        System.out.println("\nCódigos Válidos: " + validos);
        System.out.println("Alumnos Hombres en Primero: " + h1);
        System.out.println("Alumnas Mujeres en Primero: " + m1);
        System.out.println("Alumnos Hombres en Segundo: " + h2);
        System.out.println("Alumnas Mujeres en Segundo: " + m2);
    }
}

