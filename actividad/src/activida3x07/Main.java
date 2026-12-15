package activida3x07;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random r = new Random();
        System.out.print("Alumnos y asignaturas: ");
        int n = s.nextInt(), m = s.nextInt();
        double[][] a = new double[n][m];

        for (int i=0;i<n;i++)
            for (int j=0;j<m;j++)
                a[i][j] = r.nextDouble()*10;

        int op;
        do {
            System.out.print("\n1.Matriz 2.Media alumno 3.Media asignatura 0.Salir: ");
            op = s.nextInt();

            if (op == 1)
                for (double[] f:a) System.out.println(Arrays.toString(f));
            else if (op == 2 || op == 3) {
                System.out.print("Indice (desde 0): ");
                int x=s.nextInt();
                double suma=0;
                for(int j=0;j<(op==2?m:n);j++)
                    suma += op==2?a[x][j]:a[j][x];
                System.out.println("Media: "+suma/(op==2?m:n));
            }
        } while(op!=0);
        s.close();
    }
}
			