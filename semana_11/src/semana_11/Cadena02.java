
package semana_11;

import java.util.Arrays;

public class Cadena02 {

    public static void main(String[] args) {

        String[] nombres = {"Pedro", "Ana", "Luis", "Carlos", "Maria"};

        System.out.println("Nombres originales:");
        System.out.println(Arrays.toString(nombres));

        for (int i = 0; i < nombres.length - 1; i++) {

            for (int j = 0; j < nombres.length - 1 - i; j++) {

                if (nombres[j].compareToIgnoreCase(nombres[j + 1]) > 0) {

                    String auxiliar = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = auxiliar;
                }
            }
        }

        System.out.println("Nombres ordenados:");
        System.out.println(Arrays.toString(nombres));
    }
}
