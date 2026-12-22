package semana06x02;


import java.util.Scanner;

public class Actividad2x04 {

    static Scanner teclado = new Scanner(System.in);

    // Funcion para generar una matriz de notas aleatorias
    public static double[][] generarMatrizAleatoria(
            int filas, int columnas, double limiteInferior,
            double limiteSuperior) {

        double[][] matriz = new double[filas][columnas];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                matriz[i][j] = Math.random()
                        * (limiteSuperior - limiteInferior)
                        + limiteInferior;
            }
        }

        return matriz;
    }

    // Procedimiento para escribir la matriz
    public static void escribirMatriz(double[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {

            System.out.print("[");

            for (int j = 0; j < matriz[i].length; j++) {

                System.out.printf("%5.2f", matriz[i][j]);

                if (j < matriz[i].length - 1) {
                    System.out.print("; ");
                }
            }

            System.out.println("]");
        }
    }

    // Funcion para calcular la media de un alumno
    public static double mediaAlumno(double[][] matriz, int alumno) {

        double suma = 0;

        for (int j = 0; j < matriz[alumno].length; j++) {
            suma = suma + matriz[alumno][j];
        }

        return suma / matriz[alumno].length;
    }

    // Funcion para calcular la media de una asignatura
    public static double mediaAsignatura(double[][] matriz,
                                         int asignatura) {

        double suma = 0;

        for (int i = 0; i < matriz.length; i++) {
            suma = suma + matriz[i][asignatura];
        }

        return suma / matriz.length;
    }

    // Programa principal
    public static void main(String[] args) {

        int alumnos;
        int asignaturas;

        // Leer y validar el numero de alumnos
        do {
            System.out.print("Numero de alumnos: ");
            alumnos = teclado.nextInt();

            if (alumnos <= 0) {
                System.out.println("El numero de alumnos debe ser positivo.");
            }

        } while (alumnos <= 0);

        // Leer y validar el numero de asignaturas
        do {
            System.out.print("Numero de asignaturas: ");
            asignaturas = teclado.nextInt();

            if (asignaturas <= 0) {
                System.out.println(
                        "El numero de asignaturas debe ser positivo.");
            }

        } while (asignaturas <= 0);

        // Generar la matriz de notas
        double[][] notas = generarMatrizAleatoria(
                alumnos, asignaturas, 0.0, 10.0);

        int opcion;

        // Menu principal
        do {
            System.out.println("\n===== MENU DE NOTAS =====");
            System.out.println("0) Salir del programa");
            System.out.println("1) Escribir matriz de notas");
            System.out.println("2) Media de un alumno");
            System.out.println("3) Media de una asignatura");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();

            if (opcion < 0 || opcion > 3) {

                System.out.println(
                        "La opción de menú debe estar comprendida entre 0 y 3.");

            } else {

                switch (opcion) {

                    case 0:
                        System.out.println("Programa finalizado.");
                        break;

                    case 1:
                        System.out.println("\nMATRIZ DE NOTAS:");
                        escribirMatriz(notas);
                        break;

                    case 2:
                        int alumno;

                        do {
                            System.out.print(
                                    "Ingrese el alumno (0 a "
                                    + (alumnos - 1) + "): ");

                            alumno = teclado.nextInt();

                            if (alumno < 0 || alumno >= alumnos) {
                                System.out.println(
                                        "Error: alumno fuera de rango.");
                            }

                        } while (alumno < 0 || alumno >= alumnos);

                        System.out.printf(
                                "Media del alumno %d: %.2f%n",
                                alumno, mediaAlumno(notas, alumno));
                        break;

                    case 3:
                        int asignatura;

                        do {
                            System.out.print(
                                    "Ingrese la asignatura (0 a "
                                    + (asignaturas - 1) + "): ");

                            asignatura = teclado.nextInt();

                            if (asignatura < 0
                                    || asignatura >= asignaturas) {
                                System.out.println(
                                        "Error: asignatura fuera de rango.");
                            }

                        } while (asignatura < 0
                                || asignatura >= asignaturas);

                        System.out.printf(
                                "Media de la asignatura %d: %.2f%n",
                                asignatura,
                                mediaAsignatura(notas, asignatura));
                        break;
                }
            }

        } while (opcion != 0);

        teclado.close();
    }
}
