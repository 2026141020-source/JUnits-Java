package actividad06;

import java.util.Scanner;

public class actividad06x07 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int alumno = 1;
        int unidad;
        int noDerecho = 0;

        double calificacion;
        double suma;
        double promedio;

        while (alumno <= 40) {

            suma = 0;
            unidad = 1;

            System.out.println("\n--- ALUMNO " + alumno + " ---");

            while (unidad <= 5) {

                System.out.print(
                    "Ingrese calificacion de la unidad "
                    + unidad + ": "
                );

                calificacion = teclado.nextDouble();

                suma = suma + calificacion;

                unidad++;
            }

            promedio = suma / 5;

            System.out.println("Promedio: " + promedio);

            if (promedio < 7) {
                noDerecho++;
            }

            alumno++;
        }

        System.out.println("\n======================================");
        System.out.println("RESULTADO FINAL");
        System.out.println("======================================");
        System.out.println(
            "Alumnos sin derecho al examen de nivelacion: "
            + noDerecho
        );

        teclado.close();
    }
}
