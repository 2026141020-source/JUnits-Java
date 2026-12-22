package actividad07;

import java.util.Scanner;

public class actividad07x05 {
	

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n;
        int alumno = 1;

        double calificacion;
        double suma = 0;
        double promedio;

        System.out.print("Ingrese cantidad de alumnos: ");
        n = teclado.nextInt();

        while (alumno <= n) {

            System.out.print("Ingrese calificacion del alumno "
                    + alumno + ": ");

            calificacion = teclado.nextDouble();

            suma = suma + calificacion;

            alumno++;
        }

        promedio = suma / n;

        System.out.println("\n==============================");
        System.out.println("RESULTADO");
        System.out.println("==============================");
        System.out.println("Promedio del grupo: " + promedio);

        teclado.close();
    }
}