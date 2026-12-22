package semana06x02;

import java.util.Scanner;

public class Actividad2x01 {

    static Scanner teclado = new Scanner(System.in);

    // Procedimiento para leer la matriz
    public static void leerMatriz(int[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                System.out.print("¿Número Entero (" + i + "," + j + ")? ");
                matriz[i][j] = teclado.nextInt();
            }
        }
    }

    // Procedimiento para escribir la matriz
    public static void escribirMatriz(int[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {

            System.out.print("[");

            for (int j = 0; j < matriz[i].length; j++) {

                System.out.print(matriz[i][j]);

                if (j < matriz[i].length - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");
        }
    }

    // Programa principal
    public static void main(String[] args) {

        int[][] matriz = new int[4][4];

        // Leer los 16 números
        leerMatriz(matriz);

        // Mostrar la matriz
        System.out.println("\nMATRIZ:");
        escribirMatriz(matriz);

        // Inicializar mínimo y máximo
        int minimo = matriz[0][0];
        int maximo = matriz[0][0];

        int filaMin = 0;
        int columnaMin = 0;

        int filaMax = 0;
        int columnaMax = 0;

        // Buscar mínimo, máximo y sus posiciones
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                if (matriz[i][j] < minimo) {
                    minimo = matriz[i][j];
                    filaMin = i;
                    columnaMin = j;
                }

                if (matriz[i][j] > maximo) {
                    maximo = matriz[i][j];
                    filaMax = i;
                    columnaMax = j;
                }
            }
        }

        // Mostrar resultados
        System.out.println("Mínimo: " + minimo);
        System.out.println("Primera Posición del Mínimo: ("
                + filaMin + "," + columnaMin + ")");

        System.out.println("Máximo: " + maximo);
        System.out.println("Primera Posición del Máximo: ("
                + filaMax + "," + columnaMax + ")");

        teclado.close();
    }
}
