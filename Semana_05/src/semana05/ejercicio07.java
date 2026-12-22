package semana05;


public class ejercicio07 {

    public static long ackermann(long m, long n) {

        // Caso 1: m es igual a cero
        if (m == 0) {
            return n + 1;
        }

        // Caso 2: m es mayor que cero y n es cero
        if (m > 0 && n == 0) {
            return ackermann(m - 1, 1);
        }

        // Caso 3: m y n son mayores que cero
        return ackermann(m - 1, ackermann(m, n - 1));
    }

    public static void main(String[] args) {

        long m = 2;
        long n = 1;

        if (m < 0 || n < 0) {
            System.out.println("Los valores deben ser no negativos.");
        } else {
            long resultado = ackermann(m, n);

            System.out.println("A(" + m + ", " + n + ") = " + resultado);
        }
    }
}