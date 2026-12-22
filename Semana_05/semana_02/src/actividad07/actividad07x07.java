package actividad07;

import java.util.Scanner;

public class actividad07x07 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n;
        int alumno = 1;
        int edad;

        int cantidadHombres = 0;
        int cantidadMujeres = 0;

        double sumaHombres = 0;
        double sumaMujeres = 0;
        double sumaTotal = 0;

        double promedioHombres;
        double promedioMujeres;
        double promedioTotal;

        String sexo;

        System.out.print("Ingrese cantidad de alumnos: ");
        n = teclado.nextInt();

        while (alumno <= n) {

            System.out.println("\n==============================");
            System.out.println("ALUMNO " + alumno);
            System.out.println("==============================");

            System.out.print("Ingrese sexo (H/M): ");
            sexo = teclado.next();

            System.out.print("Ingrese edad: ");
            edad = teclado.nextInt();

            sumaTotal = sumaTotal + edad;

            if (sexo.equalsIgnoreCase("H")) {

                sumaHombres = sumaHombres + edad;
                cantidadHombres++;

            } else {

                if (sexo.equalsIgnoreCase("M")) {

                    sumaMujeres = sumaMujeres + edad;
                    cantidadMujeres++;
                }
            }

            alumno++;
        }

        promedioTotal = sumaTotal / n;

        System.out.println("\n==============================");
        System.out.println("RESULTADOS");
        System.out.println("==============================");

        if (cantidadHombres > 0) {
            promedioHombres = sumaHombres / cantidadHombres;
            System.out.printf("Promedio de hombres: %.2f%n", promedioHombres);
        } else {
            System.out.println("No hay hombres registrados.");
        }

        if (cantidadMujeres > 0) {
            promedioMujeres = sumaMujeres / cantidadMujeres;
            System.out.printf("Promedio de mujeres: %.2f%n", promedioMujeres);
        } else {
            System.out.println("No hay mujeres registradas.");
        }

        System.out.printf("Promedio de todo el grupo: %.2f%n", promedioTotal);

        teclado.close();
    }
}