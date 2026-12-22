package actividad03_Pilas;


import java.util.ArrayList;
import java.util.Scanner;

public class ejercicio07 {

    public static long ackermann(int m, long n) {

        ArrayList<Integer> pila = new ArrayList<>();
        pila.add(m);

        while (!pila.isEmpty()) {

            m = pila.remove(pila.size() - 1);

            if (m == 0) {

                n = Math.addExact(n, 1L);

            } else if (n == 0) {

                pila.add(m - 1);
                n = 1;

            } else {

                pila.add(m - 1);
                pila.add(m);
                n--;
            }
        }

        return n;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese m: ");
        int m = teclado.nextInt();

        System.out.print("Ingrese n: ");
        long n = teclado.nextLong();

        if (m < 0 || n < 0) {

            System.out.println("Los valores deben ser no negativos.");

        } else {

            try {

                long resultado = ackermann(m, n);

                System.out.println(
                        "A(" + m + ", " + n + ") = " + resultado);

            } catch (ArithmeticException e) {

                System.out.println("El resultado supera el tipo long.");
            }
        }

        teclado.close();
    }
}