
package semana_11;

import java.util.Arrays;

public class Cadena03 {

    public static void quickSort(String[] datos, int inicio, int fin) {

        if (inicio < fin) {

            int posicion = particion(datos, inicio, fin);

            quickSort(datos, inicio, posicion - 1);
            quickSort(datos, posicion + 1, fin);
        }
    }

    public static int particion(String[] datos, int inicio, int fin) {

        String pivote = datos[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {

            if (datos[j].compareToIgnoreCase(pivote) <= 0) {

                i++;

                String auxiliar = datos[i];
                datos[i] = datos[j];
                datos[j] = auxiliar;
            }
        }

        String auxiliar = datos[i + 1];
        datos[i + 1] = datos[fin];
        datos[fin] = auxiliar;

        return i + 1;
    }

    public static void main(String[] args) {

        String[] palabras = {
            "Sistemas", "Ingenieria", "Programacion",
            "Algoritmos", "Estructuras", "Computadora"
        };

        System.out.println("Cadenas originales:");
        System.out.println(Arrays.toString(palabras));

        quickSort(palabras, 0, palabras.length - 1);

        System.out.println("Cadenas ordenadas:");
        System.out.println(Arrays.toString(palabras));
    }
}
