
package semana_10;

import java.util.Arrays;

public class semana10x04 {

    public static int busqBinaria(int[] xVector, int origen) {

        int bajo = 0;
        int alto = xVector.length - 1;

        while (bajo <= alto) {

            int medio = (bajo + alto) / 2;

            if (xVector[medio] == origen) {
                return medio;

            } else if (xVector[medio] < origen) {
                bajo = medio + 1;

            } else {
                alto = medio - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] xA = {-5, -1, 2, 3, 3, 3, 3, 3, 7, 8, 9, 14};

        System.out.println(Arrays.toString(xA));

        int origen = 3;

        int x = busqBinaria(xA, origen);

        if (x != -1) {

            System.out.println("Numero encontrado:");

            System.out.println("xA[" + x + "]");

            int i = x - 1;

            while (i >= 0 && xA[i] == origen) {
                System.out.println("xA[" + i + "]");
                i--;
            }

            i = x + 1;

            while (i < xA.length && xA[i] == origen) {
                System.out.println("xA[" + i + "]");
                i++;
            }

        } else {
            System.out.println("NO Encontrado");
        }
    }
}
