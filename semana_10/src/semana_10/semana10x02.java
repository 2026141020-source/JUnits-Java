
package semana_10;

public class semana10x02 {

    public static int busquedalinial(int[] xvector, int origen, int[] indices) {

        int cantidad = 0;

        for (int i = 0; i < xvector.length; i++) {

            if (xvector[i] == origen) {

                indices[cantidad] = i;
                
                cantidad++;

            }
        }

        return cantidad;
    }

    public static void main(String[] args) {

        int[] xA = {8, -5, 8, 3, 8, 7, 4, 8, 1, 8, 9, 8};

        int[] indices = new int[xA.length];

        int x;

        x = busquedalinial(xA, 8, indices);

        if (x != 0) {

            System.out.print("El numero 8 esta en los indices = [");

            for (int i = 0; i < x; i++) {

                System.out.print(indices[i]);

                if (i < x - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");

        } else {

            System.out.println("No encontrado");
        }
    }
}

