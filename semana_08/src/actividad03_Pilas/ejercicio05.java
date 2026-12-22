package actividad03_Pilas;


import java.util.ArrayList;
import java.util.Scanner;

public class ejercicio05 {

    public static boolean eliminar(
            ArrayList<Integer> pila, int buscado) {

        ArrayList<Integer> auxiliar = new ArrayList<>();
        boolean encontrado = false;

        while (!pila.isEmpty()) {

            int dato = pila.remove(pila.size() - 1);

            if (dato == buscado) {
                encontrado = true;
                break;
            }

            auxiliar.add(dato);
        }

        while (!auxiliar.isEmpty()) {
            pila.add(auxiliar.remove(auxiliar.size() - 1));
        }

        return encontrado;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        ArrayList<ArrayList<Integer>> pilas = new ArrayList<>();

        for (int p = 0; p < 5; p++) {
            pilas.add(new ArrayList<>());
        }

        while (true) {

            System.out.print("Ingrese i (0 para terminar): ");
            int i = teclado.nextInt();

            if (i == 0) {
                break;
            }

            if (i < -5 || i > 5) {
                System.out.println("Número de pila inválido.");
                continue;
            }

            System.out.print("Ingrese j: ");
            int j = teclado.nextInt();

            System.out.print("Ingrese k (-1 para vaciar, 0 para operar): ");
            int k = teclado.nextInt();

            int posicion = Math.abs(i) - 1;
            ArrayList<Integer> pila = pilas.get(posicion);

            if (k == -1) {

                pila.clear();
                System.out.println("Pila vaciada.");

            } else if (k == 0) {

                if (i > 0) {
                    pila.add(j);
                    System.out.println("Elemento agregado.");
                } else if (eliminar(pila, j)) {
                    System.out.println("Elemento eliminado.");
                } else {
                    System.out.println("El elemento no existe.");
                }

            } else {
                System.out.println("El valor de k no es válido.");
            }
        }

        for (int p = 0; p < 5; p++) {
            System.out.println("P" + (p + 1) + ": " + pilas.get(p));
        }

        teclado.close();
    }
}