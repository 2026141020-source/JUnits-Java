
package semana_10;

public class semana10x01 {

    public static int busquedaLineal(int[] xvector, int origen) {

        for (int i = 0; i < xvector.length; i++) {

            if (xvector[i] == origen) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] xa = {8, -5, 3,5,5, 7, 4, 1, 9};

        int x;

        x = busquedaLineal(xa, -5);

        if (x != -1) {
            System.out.println("Encontrado en la posición: " + x);
            System.out.println("Elemento encontrado: " + xa[x]);
        } else {
            System.out.println("No encontrado");
        }
    }
}
