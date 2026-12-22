
package semana05;

import java.util.Arrays;

public class ejercicio05 {

    // A) Producto de dos numeros naturales
    public static int producto(int a, int b) {

        if (b == 0) {
            return 0;
        }

        return a + producto(a, b - 1);
    }

    // B) Generar las permutaciones de una lista
    public static void permutaciones(int[] numeros, int posicion) {

        // Caso base
        if (posicion == numeros.length) {
            System.out.println(Arrays.toString(numeros));
            return;
        }

        // Probar cada numero en la posicion actual
        for (int i = posicion; i < numeros.length; i++) {

            intercambiar(numeros, posicion, i);

            permutaciones(numeros, posicion + 1);

            // Restaurar el arreglo
            intercambiar(numeros, posicion, i);
        }
    }

    // Metodo auxiliar para intercambiar dos numeros
    public static void intercambiar(int[] numeros, int i, int j) {

        int temporal = numeros[i];
        numeros[i] = numeros[j];
        numeros[j] = temporal;
    }

    public static void main(String[] args) {

        // Probar el producto
        System.out.println("PRODUCTO RECURSIVO");
        System.out.println("4 x 3 = " + producto(4, 3));

        // Probar las permutaciones
        System.out.println();
        System.out.println("PERMUTACIONES");

        int[] lista = {1, 2, 3};

        permutaciones(lista, 0);
    }
}