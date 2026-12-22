package actividad02;

public class Ejercicio01 {

    // Método auxiliar para llenar el arreglo
    private static int[] poblarArreglo(int longitud) {

        int[] arreglo = new int[longitud];

        for (int i = 0; i < longitud; i++) {
            arreglo[i] = i;
        }

        return arreglo;
    }

    // =====================================================
    // 1. COMPLEJIDAD CONSTANTE: O(1)
    // =====================================================
    public static void ejecucionConstante(int[] arreglo) {

        long inicio = System.nanoTime();

        // Acceso directo al primer elemento
        int primero = arreglo[0];

        long fin = System.nanoTime();

        double tiempoTranscurrido =
                (fin - inicio) / 1_000_000.0;

        System.out.printf(
                "O(1) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: 1 | Valor: %d%n",
                tiempoTranscurrido,
                arreglo.length,
                primero
        );
    }

    // =====================================================
    // 2. COMPLEJIDAD LOGARÍTMICA: O(log n)
    // =====================================================
    public static int ejecucionLogaritmica(int[] arreglo, int paso) {

        if (paso <= 1) {
            System.out.println("El paso debe ser mayor que 1.");
            return 0;
        }

        long inicio = System.nanoTime();

        int contador = 0;

        // El índice se multiplica por paso
        for (int i = 1; i < arreglo.length; i *= paso) {
            contador++;
        }

        long fin = System.nanoTime();

        double tiempoTranscurrido =
                (fin - inicio) / 1_000_000.0;

        System.out.printf(
                "O(log n) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: %d%n",
                tiempoTranscurrido,
                arreglo.length,
                contador
        );

        return contador;
    }

    // =====================================================
    // 3. COMPLEJIDAD LINEAL: O(n)
    // =====================================================
    public static int ejecucionLineal(int[] arreglo) {

        long inicio = System.nanoTime();

        int contador = 0;

        // Recorre todos los elementos del arreglo
        for (int i = 0; i < arreglo.length; i++) {
            contador++;
        }

        long fin = System.nanoTime();

        double tiempoTranscurrido =
                (fin - inicio) / 1_000_000.0;

        System.out.printf(
                "O(n) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: %d%n",
                tiempoTranscurrido,
                arreglo.length,
                contador
        );

        return contador;
    }

    // =====================================================
    // 4. COMPLEJIDAD CUADRÁTICA: O(n²)
    // =====================================================
    public static int ejecucionCuadratica(int[] arreglo) {

        long inicio = System.nanoTime();

        int contador = 0;

        // Doble bucle: n * n
        for (int i = 0; i < arreglo.length; i++) {

            for (int j = 0; j < arreglo.length; j++) {
                contador++;
            }
        }

        long fin = System.nanoTime();

        double tiempoTranscurrido =
                (fin - inicio) / 1_000_000.0;

        System.out.printf(
                "O(n²) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: %d%n",
                tiempoTranscurrido,
                arreglo.length,
                contador
        );

        return contador;
    }

    // =====================================================
    // MÉTODO PRINCIPAL
    // =====================================================
    public static void main(String[] args) {

        System.out.println("--- PRUEBAS DE COMPLEJIDAD TEMPORAL ---\n");

        int n = 5000;

        int[] arreglo = poblarArreglo(n);

        // O(1)
        ejecucionConstante(arreglo);

        // O(log n)
        ejecucionLogaritmica(arreglo, 2);

        // O(n)
        ejecucionLineal(arreglo);

        // O(n²)
        ejecucionCuadratica(arreglo);
    }
}