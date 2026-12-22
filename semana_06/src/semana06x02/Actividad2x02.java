package semana06x02;


public class Actividad2x02 {

    // Generar números aleatorios en la matriz
    public static void generarMatrizAleatoria(
            int[][] matriz, int limiteInferior, int limiteSuperior) {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                matriz[i][j] = (int) (Math.random()
                        * (limiteSuperior - limiteInferior + 1))
                        + limiteInferior;
            }
        }
    }

    // Mostrar la matriz con columnas alineadas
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

    // Programa principal
    public static void main(String[] args) {

        int[][] matriz = new int[8][8];

        // Generar la matriz con números del 1 al 100
        generarMatrizAleatoria(matriz, 1, 100);

        // Mostrar la matriz
        System.out.println("MATRIZ:");
        escribirMatriz(matriz);

        // Sumar los elementos de cada fila
        for (int i = 0; i < matriz.length; i++) {

            int sumaFila = 0;

            for (int j = 0; j < matriz[i].length; j++) {
                sumaFila = sumaFila + matriz[i][j];
            }

            System.out.println("Suma de Fila " + i + ": " + sumaFila);
        }

        // Sumar los elementos de cada columna
        for (int j = 0; j < matriz[0].length; j++) {

            int sumaColumna = 0;

            for (int i = 0; i < matriz.length; i++) {
                sumaColumna = sumaColumna + matriz[i][j];
            }

            System.out.println("Suma de Columna " + j + ": " + sumaColumna);
        }
    }
}
