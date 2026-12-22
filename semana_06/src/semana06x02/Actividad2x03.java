package semana06x02;


import java.util.Scanner;

public class Actividad2x03 {

    static Scanner teclado = new Scanner(System.in);

    // Funcion que genera y devuelve una matriz aleatoria
    public static int[][] generarMatrizAleatoria(
            int filas, int columnas, int limiteInferior, int limiteSuperior) {

        int[][] matriz = new int[filas][columnas];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                matriz[i][j] = (int) (Math.random()
                        * (limiteSuperior - limiteInferior + 1))
                        + limiteInferior;
            }
        }

        return matriz;
    }

    // Procedimiento que muestra la matriz
    public static void escribirMatriz(int[][] matriz) {

        for (int i = 0; i < matriz.length; i++) {

            System.out.print("[");

            for (int j = 0; j < matriz[i].length; j++) {

                System.out.printf("%3d", matriz[i][j]);

                if (j < matriz[i].length - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");
        }
    }

    public static void main(String[] args) {

        // Generar una matriz de 8 filas y 8 columnas
        int[][] matriz = generarMatrizAleatoria(8, 8, 1, 100);

        System.out.println("MATRIZ ORIGINAL:");
        escribirMatriz(matriz);

        // Leer y validar la primera fila
        int fila1;

        do {
            System.out.print("Ingrese la primera fila (0-7): ");
            fila1 = teclado.nextInt();

            if (fila1 < 0 || fila1 > 7) {
                System.out.println("Error: la fila debe estar entre 0 y 7.");
            }

        } while (fila1 < 0 || fila1 > 7);

        // Leer y validar la segunda fila
        int fila2;

        do {
            System.out.print("Ingrese la segunda fila (0-7): ");
            fila2 = teclado.nextInt();

            if (fila2 < 0 || fila2 > 7) {
                System.out.println("Error: la fila debe estar entre 0 y 7.");
            }

        } while (fila2 < 0 || fila2 > 7);

        // Intercambiar los elementos de las dos filas
        for (int j = 0; j < matriz[0].length; j++) {

            int auxiliar = matriz[fila1][j];

            matriz[fila1][j] = matriz[fila2][j];

            matriz[fila2][j] = auxiliar;
        }

        // Mostrar la matriz modificada
        System.out.println("MATRIZ MODIFICADA:");
        escribirMatriz(matriz);

        teclado.close();
    }
}
