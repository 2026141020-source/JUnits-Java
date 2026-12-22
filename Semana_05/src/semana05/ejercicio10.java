
package semana05;

public class ejercicio10{

    // Devuelve el mayor de dos numeros
    public static int max(int x, int y) {
        if (x > y) {
            return x;
        } else {
            return y;
        }
    }

    // Devuelve el mayor de los primeros n elementos
    public static int maxarray(int[] a, int n) {

        // Validar el arreglo y la cantidad de elementos
        if (a == null || n < 1 || n > a.length) {
            throw new IllegalArgumentException(
                "El arreglo no es valido o n esta fuera de rango."
            );
        }

        // Caso base
        if (n == 1) {
            return a[0];
        }

        // Llamada recursiva
        return max(maxarray(a, n - 1), a[n - 1]);
    }

    public static void main(String[] args) {

        int[] numeros = {8, 3, 15, 6, 12};

        int resultado = maxarray(numeros, numeros.length);

        System.out.println("El elemento mayor es: " + resultado);
    }
}